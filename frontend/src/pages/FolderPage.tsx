import { useCallback } from "react";
import { useParams } from "react-router-dom";
import AppShell from "../components/layout/AppShell";
import Topbar from "../components/layout/Topbar";
import FolderGrid from "../components/folders/FolderGrid";
import FileList from "../components/files/FileList";
import FileDropUpload from "../components/files/FileDropUpload";
import { updateFolder } from "../api/folders";
import { moveFile } from "../api/files";
import type { DragPayload } from "../components/ui/dragPayload";

function FolderPage() {
	const { id } = useParams<{ id: string }>();
	const folderId = id ?? null;

	/**
	 * Chamado pelo FolderGrid quando um item é solto sobre um FolderCard.
	 * A página é o único lugar que conhece as duas APIs (folders + files),
	 * por isso a lógica de "mover pasta ou arquivo" vive aqui.
	 */
	const handleItemDroppedOnFolder = useCallback(
		async (payload: DragPayload, targetFolderId: string) => {
			if (payload.kind === "folder") {
				// mover pasta: chama PUT /folders com novo parentId
				await updateFolder({
					id: payload.id,
					name: "",        // o backend deve preservar o nome existente
					ownerId: "",     // idem
					parentId: targetFolderId,
				});
			} else {
				// mover arquivo: chama PUT /files/:id com novo folderId
				await moveFile(payload.id, targetFolderId);
			}
			// Não precisamos recarregar aqui — FolderGrid e FileList gerenciam
			// seus próprios estados. Bastaria chamar os loadX deles se precisar.
		},
		[],
	);

	return (
		<AppShell>
			<Topbar
				breadcrumb={[
					{ label: "Meus arquivos", to: "/" },
					{ label: "Pasta", to: `/folder/${folderId}` },
				]}
			/>

			{/* FileDropUpload envolve o main inteiro: qualquer arquivo
			    arrastado do SO sobre esta área faz upload para a pasta atual */}
			<FileDropUpload folderId={folderId} onUploaded={() => { }}>
				<main className="flex-1 space-y-8 overflow-y-auto p-6">
					{/* Para remover a feature de pastas: delete src/components/folders + linha abaixo */}
					<FolderGrid
						parentId={folderId}
						onItemDroppedOnFolder={handleItemDroppedOnFolder}
					/>

					{/* Para remover a feature de arquivos: delete src/components/files + linha abaixo */}
					<FileList folderId={folderId} />
				</main>
			</FileDropUpload>
		</AppShell>
	);
}

export default FolderPage;
