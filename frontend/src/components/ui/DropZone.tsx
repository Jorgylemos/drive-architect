import { useState, type DragEvent, type ReactNode } from "react";
import { UploadIcon } from "./icons";

type DropZoneProps = {
	children: ReactNode;
	onFilesDropped: (files: File[]) => void;
};

/**
 * Envolve uma área de conteúdo e mostra um overlay quando o usuário arrasta
 * arquivos do sistema operacional sobre ela. Arrastar itens internos da
 * aplicação (pastas/arquivos, via dragPayload) não ativa o overlay.
 */
function DropZone({ children, onFilesDropped }: DropZoneProps) {
	const [isActive, setIsActive] = useState(false);

	const isSystemFileDrag = (event: DragEvent) =>
		event.dataTransfer.types.includes("Files");

	const handleDragOver = (event: DragEvent) => {
		if (!isSystemFileDrag(event)) return;
		event.preventDefault();
		setIsActive(true);
	};

	const handleDragLeave = (event: DragEvent) => {
		if (event.currentTarget.contains(event.relatedTarget as Node)) return;
		setIsActive(false);
	};

	const handleDrop = (event: DragEvent) => {
		if (!isSystemFileDrag(event)) return;
		event.preventDefault();
		setIsActive(false);
		const files = Array.from(event.dataTransfer.files);
		if (files.length > 0) onFilesDropped(files);
	};

	return (
		<div
			onDragOver={handleDragOver}
			onDragLeave={handleDragLeave}
			onDrop={handleDrop}
			className="relative"
		>
			{children}

			{isActive && (
				<div className="pointer-events-none fixed inset-0 z-40 flex items-center justify-center bg-ink-900/50">
					<div className="flex flex-col items-center gap-3 rounded-2xl border-2 border-dashed border-brand-300 bg-white px-12 py-10 text-center">
						<div className="flex h-12 w-12 items-center justify-center rounded-full bg-brand-50 text-brand-500">
							<UploadIcon size={24} />
						</div>
						<p className="font-display text-base font-semibold text-ink-900">
							Solte para enviar
						</p>
						<p className="text-sm text-ink-400">
							Os arquivos serão adicionados a esta pasta
						</p>
					</div>
				</div>
			)}
		</div>
	);
}

export default DropZone;
