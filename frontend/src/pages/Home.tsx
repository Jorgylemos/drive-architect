import { useCallback } from "react";
import AppShell from "../components/layout/AppShell";
import Topbar from "../components/layout/Topbar";
import FolderGrid from "../components/folders/FolderGrid";
import FileDropUpload from "../components/files/FileDropUpload";
import { updateFolder } from "../api/folders";
import { moveFile } from "../api/files";
import type { DragPayload } from "../components/ui/dragPayload";

function HomePage() {
	const handleItemDroppedOnFolder = useCallback(
		async (payload: DragPayload, targetFolderId: string) => {
			if (payload.kind === "folder") {
				await updateFolder({
					id: payload.id,
					name: "",
					ownerId: "",
					parentId: targetFolderId,
				});
			} else {
				await moveFile(payload.id, targetFolderId);
			}
		},
		[],
	);

	return (
		<AppShell>
			<Topbar breadcrumb={[{ label: "Meus arquivos", to: "/" }]} />
			<FileDropUpload folderId={null} onUploaded={() => {}}>
				<main className="flex-1 overflow-y-auto p-6">
					{/* Para remover a feature de pastas: delete src/components/folders + linha abaixo */}
					<FolderGrid
						parentId={null}
						onItemDroppedOnFolder={handleItemDroppedOnFolder}
					/>
				</main>
			</FileDropUpload>
		</AppShell>
	);
}

export default HomePage;
