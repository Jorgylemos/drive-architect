import { useRef, useState, type ChangeEvent } from "react";
import Button from "../ui/Button";
import { UploadIcon } from "../ui/icons";
import { uploadFile } from "../../api/files";

type UploadFileButtonProps = {
	folderId: string | null;
	onUploaded: () => void;
};

type UploadState =
	| { phase: "idle" }
	| { phase: "registering" }            // POST /files → aguardando presigned URL
	| { phase: "uploading"; percent: number } // PUT S3 → progresso real
	| { phase: "done" }
	| { phase: "error"; message: string };

function UploadFileButton({ folderId, onUploaded }: UploadFileButtonProps) {
	const inputRef = useRef<HTMLInputElement>(null);
	const [state, setState] = useState<UploadState>({ phase: "idle" });

	const busy = state.phase === "registering" || state.phase === "uploading";

	const handleChange = async (event: ChangeEvent<HTMLInputElement>) => {
		const file = event.target.files?.[0];
		event.target.value = "";
		if (!file) return;

		// Passo 1: registrar metadados no backend → receber presigned URL
		setState({ phase: "registering" });

		try {
			await uploadFile(
				{
					ownerId: "74c6b944-04b5-4e8f-be12-bcbd23e640f7",
					folderId,
					filename: file.name,
					mimeType: file.type,
					size: file.size,
					status: "PENDING",
				},
				file,
				// Passo 2: callback de progresso do PUT para o S3
				(percent) => setState({ phase: "uploading", percent }),
			);

			setState({ phase: "done" });
			onUploaded();
		} catch (err) {
			const message =
				err instanceof Error ? err.message : "Erro desconhecido";
			setState({ phase: "error", message });
		} finally {
			setTimeout(() => setState({ phase: "idle" }), 1500);
		}
	};

	const label = () => {
		switch (state.phase) {
			case "registering":  return "Registrando...";
			case "uploading":    return `Enviando ${state.percent}%`;
			case "done":         return "Enviado ✓";
			case "error":        return "Erro ao enviar";
			default:             return "Enviar arquivo";
		}
	};

	const progressPercent =
		state.phase === "uploading" ? state.percent :
		state.phase === "done"      ? 100 : 0;

	return (
		<div className="flex flex-col items-end gap-1">
			<input ref={inputRef} type="file" className="hidden" onChange={handleChange} />

			<Button
				variant="secondary"
				icon={<UploadIcon size={16} />}
				disabled={busy}
				onClick={() => inputRef.current?.click()}
			>
				{label()}
			</Button>

			{/* Barra de progresso — só aparece durante o upload S3 real */}
			{(state.phase === "uploading" || state.phase === "done") && (
				<div className="h-0.5 w-full overflow-hidden rounded-full bg-ink-100">
					<div
						className="h-full bg-brand-500 transition-all duration-300"
						style={{ width: `${progressPercent}%` }}
					/>
				</div>
			)}

			{/* Mensagem de erro inline */}
			{state.phase === "error" && (
				<p className="text-xs text-red-500">{state.message}</p>
			)}
		</div>
	);
}

export default UploadFileButton;
