import { useEffect, useState, useCallback } from "react";
import FolderCard from "./FolderCard";
import CreateFolderDialog from "./CreateFolderDialog";
import EmptyState from "../ui/EmptyState";
import Spinner from "../ui/Spinner";
import Button from "../ui/Button";
import { FolderIcon, PlusIcon } from "../ui/icons";
import { getFolders, type FolderProps } from "../../api/folders";
import type { DragPayload } from "../ui/dragPayload";

type FolderGridProps = {
	/** id da pasta pai a ser exibida; null = raiz */
	parentId: string | null;
	/** owner fixo enquanto não há autenticação real */
	ownerId?: string;
	/** chamado quando um item é solto sobre uma das pastas listadas */
	onItemDroppedOnFolder?: (payload: DragPayload, targetFolderId: string) => void;
};

function FolderGrid({
	parentId,
	ownerId = "74c6b944-04b5-4e8f-be12-bcbd23e640f7",
	onItemDroppedOnFolder,
}: FolderGridProps) {
	const [folders, setFolders] = useState<FolderProps[]>([]);
	const [loading, setLoading] = useState(true);
	const [error, setError] = useState(false);
	const [dialogOpen, setDialogOpen] = useState(false);

	const loadFolders = useCallback(async () => {
		setLoading(true);
		setError(false);
		try {
			const data = await getFolders();
			setFolders(data.filter((folder) => folder.parentId === parentId));
		} catch {
			setError(true);
		} finally {
			setLoading(false);
		}
	}, [parentId]);

	useEffect(() => {
		// fetch ao montar / quando a pasta atual muda — padrão intencional,
		// não um efeito colateral de outra renderização.
		// eslint-disable-next-line react-hooks/set-state-in-effect
		loadFolders();
	}, [loadFolders]);

	return (
		<section className="space-y-4">
			<div className="flex items-center justify-between">
				<h2 className="font-display text-sm font-semibold uppercase tracking-wide text-ink-400">
					Pastas
				</h2>
				<Button
					variant="secondary"
					icon={<PlusIcon size={16} />}
					onClick={() => setDialogOpen(true)}
				>
					Nova pasta
				</Button>
			</div>

			{loading && (
				<div className="flex justify-center py-10">
					<Spinner />
				</div>
			)}

			{!loading && error && (
				<EmptyState
					icon={<FolderIcon size={22} />}
					title="Não foi possível carregar as pastas"
					description="Verifique se a API está disponível e tente novamente."
					action={
						<Button variant="secondary" onClick={loadFolders}>
							Tentar de novo
						</Button>
					}
				/>
			)}

			{!loading && !error && folders.length === 0 && (
				<EmptyState
					icon={<FolderIcon size={22} />}
					title="Nenhuma pasta aqui ainda"
					description="Crie uma pasta para começar a organizar seus arquivos."
					action={
						<Button onClick={() => setDialogOpen(true)}>
							Criar pasta
						</Button>
					}
				/>
			)}

			{!loading && !error && folders.length > 0 && (
				<div className="grid grid-cols-1 gap-3 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4">
					{folders.map((folder) => (
						<FolderCard
							key={folder.id}
							folder={folder}
							onChanged={loadFolders}
							onItemDropped={(payload) =>
								folder.id && onItemDroppedOnFolder?.(payload, folder.id)
							}
						/>
					))}
				</div>
			)}

			<CreateFolderDialog
				open={dialogOpen}
				parentId={parentId}
				ownerId={ownerId}
				onClose={() => setDialogOpen(false)}
				onCreated={loadFolders}
			/>
		</section>
	);
}

export default FolderGrid;
