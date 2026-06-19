import { useState, type DragEvent, type MouseEvent } from "react";
import { Link, useNavigate } from "react-router-dom";
import { setDragPayload, readDragPayload, hasDragPayload } from "../ui/dragPayload";
import { FolderIcon, EditIcon, TrashIcon, MoveIcon, MoreVerticalIcon } from "../ui/icons";
import ContextMenu, { type ContextMenuItem } from "../ui/ContextMenu";
import RenameDialog from "../ui/RenameDialog";
import MoveToDialog from "../ui/MoveToDialog";
import { renameFolder, deleteFolder, updateFolder, type FolderProps } from "../../api/folders";

type FolderCardProps = {
	folder: FolderProps;
	onChanged: () => void;
	onItemDropped?: (payload: { kind: "folder" | "file"; id: string }) => void;
};

type MenuPos = { x: number; y: number };

function FolderCard({ folder, onChanged, onItemDropped }: FolderCardProps) {
	const navigate = useNavigate();
	const [isDragOver, setIsDragOver] = useState(false);
	const [menuPos, setMenuPos]       = useState<MenuPos | null>(null);
	const [renaming, setRenaming]     = useState(false);
	const [moving, setMoving]         = useState(false);

	// ── Drag (origem) ──────────────────────────────────────────────
	const handleDragStart = (e: DragEvent) => {
		if (!folder.id) return;
		setDragPayload(e, { kind: "folder", id: folder.id });
	};

	// ── Drop (destino) ─────────────────────────────────────────────
	const handleDragOver = (e: DragEvent) => {
		if (!hasDragPayload(e)) return;
		e.preventDefault();
		setIsDragOver(true);
	};

	const handleDrop = (e: DragEvent) => {
		e.preventDefault();
		setIsDragOver(false);
		const payload = readDragPayload(e);
		if (!payload || payload.id === folder.id) return;
		onItemDropped?.(payload);
	};

	// ── Context menu ───────────────────────────────────────────────
	const openMenu = (e: MouseEvent) => {
		e.preventDefault();
		e.stopPropagation();
		setMenuPos({ x: e.clientX, y: e.clientY });
	};

	const menuItems: ContextMenuItem[] = [
		{
			label: "Abrir",
			icon: <FolderIcon size={15} />,
			onClick: () => navigate(`/folder/${folder.id}`),
		},
		{
			label: "Renomear",
			icon: <EditIcon size={15} />,
			onClick: () => setRenaming(true),
		},
		{
			label: "Mover para",
			icon: <MoveIcon size={15} />,
			onClick: () => setMoving(true),
		},
		{
			separator: true,
			label: "Excluir",
			icon: <TrashIcon size={15} />,
			danger: true,
			onClick: async () => {
				if (!folder.id) return;
				await deleteFolder(folder.id);
				onChanged();
			},
		},
	];

	return (
		<>
			<Link
				to={`/folder/${folder.id}`}
				draggable
				onDragStart={handleDragStart}
				onDragOver={handleDragOver}
				onDragLeave={() => setIsDragOver(false)}
				onDrop={handleDrop}
				onContextMenu={openMenu}
				className={`group relative flex items-center gap-3 rounded-xl border bg-white px-4 py-3.5 shadow-card transition-all duration-150 hover:-translate-y-0.5 hover:border-brand-200 hover:shadow-card-hover ${
					isDragOver ? "border-brand-400 ring-2 ring-brand-100" : "border-ink-100"
				}`}
			>
				<div className="flex h-10 w-10 flex-shrink-0 items-center justify-center rounded-lg bg-brand-50 text-brand-500 transition-colors group-hover:bg-brand-500 group-hover:text-white">
					<FolderIcon size={20} />
				</div>
				<span className="min-w-0 flex-1 truncate text-sm font-medium text-ink-900">
					{folder.name}
				</span>

				{/* Botão ⋮ visível no hover */}
				<button
					tabIndex={-1}
					onClick={openMenu}
					className="absolute right-2.5 top-1/2 -translate-y-1/2 flex h-7 w-7 items-center justify-center rounded-md text-ink-300 opacity-0 transition-opacity hover:bg-ink-100 hover:text-ink-700 group-hover:opacity-100"
					title="Mais opções"
				>
					<MoreVerticalIcon size={15} />
				</button>
			</Link>

			{menuPos && (
				<ContextMenu
					x={menuPos.x}
					y={menuPos.y}
					items={menuItems}
					onClose={() => setMenuPos(null)}
				/>
			)}

			<RenameDialog
				open={renaming}
				initialName={folder.name}
				title="Renomear pasta"
				onClose={() => setRenaming(false)}
				onConfirm={async (newName) => {
					if (!folder.id) return;
					await renameFolder(folder.id, newName);
					onChanged();
				}}
			/>

			<MoveToDialog
				open={moving}
				excludeId={folder.id}
				onClose={() => setMoving(false)}
				onConfirm={async (targetFolderId) => {
					if (!folder.id) return;
					await updateFolder({ ...folder, parentId: targetFolderId });
					onChanged();
				}}
			/>
		</>
	);
}

export default FolderCard;
