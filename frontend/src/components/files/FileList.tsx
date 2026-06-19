import { useCallback, useEffect, useState } from "react";
import FileRow from "./FileRow";
import UploadFileButton from "./UploadFileButton";
import EmptyState from "../ui/EmptyState";
import Spinner from "../ui/Spinner";
import { FileIcon } from "../ui/icons";
import { getFiles, type FileProps } from "../../api/files";

type FileListProps = {
	/** id da pasta cujos arquivos devem ser exibidos; null = raiz */
	folderId: string | null;
};

function FileList({ folderId }: FileListProps) {
	const [files, setFiles] = useState<FileProps[]>([]);
	const [loading, setLoading] = useState(true);
	const [error, setError] = useState(false);

	const loadFiles = useCallback(async () => {
		setLoading(true);
		setError(false);
		try {
			const data = await getFiles();
			setFiles(data.filter((file) => file.folderId === folderId));
		} catch {
			setError(true);
		} finally {
			setLoading(false);
		}
	}, [folderId]);

	useEffect(() => {
		// fetch ao montar / quando a pasta atual muda — padrão intencional,
		// não um efeito colateral de outra renderização.
		// eslint-disable-next-line react-hooks/set-state-in-effect
		loadFiles();
	}, [loadFiles]);

	return (
		<section className="space-y-4">
			<div className="flex items-center justify-between">
				<h2 className="font-display text-sm font-semibold uppercase tracking-wide text-ink-400">
					Arquivos
				</h2>
				<UploadFileButton folderId={folderId} onUploaded={loadFiles} />
			</div>

			{loading && (
				<div className="flex justify-center py-10">
					<Spinner />
				</div>
			)}

			{!loading && error && (
				<EmptyState
					icon={<FileIcon size={22} />}
					title="Não foi possível carregar os arquivos"
					description="Verifique se a API está disponível e tente novamente."
				/>
			)}

			{!loading && !error && files.length === 0 && (
				<EmptyState
					icon={<FileIcon size={22} />}
					title="Nenhum arquivo aqui ainda"
					description="Envie um arquivo para esta pasta."
				/>
			)}

			{!loading && !error && files.length > 0 && (
				<div className="rounded-xl border border-ink-100 bg-ink-50/60 p-2">
					{files.map((file) => (
						<FileRow key={file.id ?? file.filename} file={file} onChanged={loadFiles} />
					))}
				</div>
			)}
		</section>
	);
}

export default FileList;
