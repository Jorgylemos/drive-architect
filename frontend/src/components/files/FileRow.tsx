import { useState, type DragEvent, type MouseEvent } from "react";
import { setDragPayload } from "../ui/dragPayload";
import { downloadFileUrl, renameFile, moveFile, deleteFile, type FileProps } from "../../api/files";
import { FileIcon, DownloadIcon, EditIcon, TrashIcon, MoveIcon, MoreVerticalIcon } from "../ui/icons";
import ContextMenu, { type ContextMenuItem } from "../ui/ContextMenu";
import RenameDialog from "../ui/RenameDialog";
import MoveToDialog from "../ui/MoveToDialog";

type FileRowProps = {
	file: FileProps;
	onChanged: () => void;
};

function formatSize(bytes?: number) {
	if (!bytes) return "—";
	const units = ["B", "KB", "MB", "GB"];
	let value = bytes;
	let unit = 0;
	while (value >= 1024 && unit < units.length - 1) { value /= 1024; unit++; }
	return `${value.toFixed(value < 10 ? 1 : 0)} ${units[unit]}`;
}

type MenuPos = { x: number; y: number };

function FileRow({ file, onChanged }: FileRowProps) {
	const [menuPos, setMenuPos] = useState<MenuPos | null>(null);
	const [renaming, setRenaming] = useState(false);
	const [moving, setMoving] = useState(false);

	const openMenu = (e: MouseEvent) => {
		e.preventDefault();
		e.stopPropagation();
		setMenuPos({ x: e.clientX, y: e.clientY });
	};

	const handleDragStart = (e: DragEvent) => {
		if (!file.id) return;
		setDragPayload(e, { kind: "file", id: file.id });
	};

	const menuItems: ContextMenuItem[] = [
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
				if (!file.id) return;
				await deleteFile(file.id);
				onChanged();
			},
		},
	];

	return (
		<>
			<div
				draggable={Boolean(file.id)}
				onDragStart={handleDragStart}
				onContextMenu={openMenu}
				className="group flex items-center gap-3 rounded-lg border border-transparent px-3 py-2.5 transition-colors hover:border-ink-100 hover:bg-white"
			>
				<div className="flex h-9 w-9 flex-shrink-0 cursor-grab items-center justify-center rounded-lg bg-ink-100 text-ink-600">
					<FileIcon size={18} />
				</div>

				<span className="min-w-0 flex-1 truncate text-sm text-ink-900">
					{file.filename}
				</span>

				<span className="hidden w-20 flex-shrink-0 text-right text-xs text-ink-400 sm:block">
					{formatSize(file.size)}
				</span>

				{/* Ações inline — visíveis no hover */}
				<div className="flex items-center gap-1 opacity-0 transition-opacity group-hover:opacity-100">
					<a
						href={file.id ? downloadFileUrl(file.id) : undefined}
						onClick={(e) => e.stopPropagation()}
						className="flex h-7 w-7 items-center justify-center rounded-md text-ink-400 hover:bg-brand-50 hover:text-brand-600"
						title="Baixar"
					>
						<DownloadIcon size={15} />
					</a>
					<button
						onClick={openMenu}
						className="flex h-7 w-7 items-center justify-center rounded-md text-ink-400 hover:bg-ink-100 hover:text-ink-700"
						title="Mais opções"
					>
						<MoreVerticalIcon size={15} />
					</button>
				</div>
			</div>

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
				initialName={file.filename}
				title="Renomear arquivo"
				onClose={() => setRenaming(false)}
				onConfirm={async (newName) => {
					if (!file.id) return;
					await renameFile(file.id, newName);
					onChanged();
				}}
			/>

			<MoveToDialog
				open={moving}
				excludeId={file.folderId ?? undefined}
				onClose={() => setMoving(false)}
				onConfirm={async (targetFolderId) => {
					if (!file.id) return;
					await moveFile(file.id, targetFolderId);
					onChanged();
				}}
			/>
		</>
	);
}

export default FileRow;
