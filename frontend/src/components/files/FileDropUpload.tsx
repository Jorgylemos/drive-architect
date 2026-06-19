import { useState, type ReactNode } from "react";
import DropZone from "../ui/DropZone";
import { uploadFile } from "../../api/files";

type UploadItem = {
	name: string;
	phase: "registering" | "uploading" | "done" | "error";
	percent: number;
	error?: string;
};

type FileDropUploadProps = {
	folderId: string | null;
	onUploaded: () => void;
	children: ReactNode;
};

function FileDropUpload({ folderId, onUploaded, children }: FileDropUploadProps) {
	const [queue, setQueue] = useState<UploadItem[]>([]);

	const update = (name: string, patch: Partial<UploadItem>) =>
		setQueue((q) => q.map((i) => (i.name === name ? { ...i, ...patch } : i)));

	const handleFilesDropped = async (files: File[]) => {
		setQueue((q) => [
			...q,
			...files.map((f) => ({
				name: f.name,
				phase: "registering" as const,
				percent: 0,
			})),
		]);

		await Promise.all(
			files.map(async (file) => {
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
						(percent) => update(file.name, { phase: "uploading", percent }),
					);
					update(file.name, { phase: "done", percent: 100 });
				} catch (err) {
					update(file.name, {
						phase: "error",
						error: err instanceof Error ? err.message : "Erro ao enviar",
					});
				}
			}),
		);

		onUploaded();
		setTimeout(() => setQueue([]), 2000);
	};

	return (
		<DropZone onFilesDropped={handleFilesDropped}>
			{children}

			{queue.length > 0 && (
				<div className="fixed bottom-6 right-6 z-30 flex flex-col gap-2">
					{queue.map((item) => (
						<div
							key={item.name}
							className="w-64 rounded-xl bg-ink-900 px-4 py-3 shadow-card-hover"
						>
							<div className="flex items-center justify-between gap-2">
								<span className="min-w-0 flex-1 truncate text-xs font-medium text-white">
									{item.name}
								</span>
								<span className="flex-shrink-0 text-xs text-ink-300">
									{item.phase === "registering" && "Registrando..."}
									{item.phase === "uploading"   && `${item.percent}%`}
									{item.phase === "done"        && "✓"}
									{item.phase === "error"       && "Erro"}
								</span>
							</div>

							{item.phase === "error" ? (
								<p className="mt-1 truncate text-xs text-red-400">{item.error}</p>
							) : (
								<div className="mt-2 h-1 overflow-hidden rounded-full bg-white/15">
									<div
										className="h-full rounded-full bg-brand-300 transition-all duration-300"
										style={{
											width: item.phase === "done" ? "100%" :
											       item.phase === "uploading" ? `${item.percent}%` : "15%",
										}}
									/>
								</div>
							)}
						</div>
					))}
				</div>
			)}
		</DropZone>
	);
}

export default FileDropUpload;
