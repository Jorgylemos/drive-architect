import { useState, useEffect } from "react";
import Button from "./Button";
import Spinner from "./Spinner";
import { FolderIcon } from "./icons";
import { getFolders, type FolderProps } from "../../api/folders";

type MoveToDialogProps = {
	open: boolean;
	/** id do item sendo movido — não pode ser destino de si mesmo */
	excludeId?: string;
	onClose: () => void;
	onConfirm: (targetFolderId: string | null) => Promise<void>;
};

function MoveToDialog({ open, excludeId, onClose, onConfirm }: MoveToDialogProps) {
	const [folders, setFolders] = useState<FolderProps[]>([]);
	const [loading, setLoading] = useState(false);
	const [selected, setSelected] = useState<string | null>(null);
	const [submitting, setSubmitting] = useState(false);

	useEffect(() => {
		if (!open) return;
		// Resetar + buscar pastas ao abrir o modal — padrão intencional.
		// eslint-disable-next-line react-hooks/set-state-in-effect
		setSelected(null);
		setLoading(true);
		getFolders()
			.then((data) => setFolders(data.filter((f) => f.id !== excludeId)))
			.catch(() => setFolders([]))
			.finally(() => setLoading(false));
	}, [open, excludeId]);

	if (!open) return null;

	const handleConfirm = async () => {
		setSubmitting(true);
		try {
			await onConfirm(selected);
			onClose();
		} finally {
			setSubmitting(false);
		}
	};

	return (
		<div className="fixed inset-0 z-50 flex items-center justify-center bg-ink-900/40 px-4">
			<div className="w-full max-w-sm rounded-xl bg-white shadow-card-hover">
				<div className="border-b border-ink-100 px-5 py-4">
					<h2 className="font-display text-lg font-semibold text-ink-900">Mover para</h2>
					<p className="text-sm text-ink-400">Escolha a pasta de destino</p>
				</div>

				<div className="max-h-64 overflow-y-auto p-2">
					{/* Opção: raiz */}
					<button
						onClick={() => setSelected(null)}
						className={`flex w-full items-center gap-2.5 rounded-lg px-3 py-2 text-sm transition-colors ${
							selected === null
								? "bg-brand-50 text-brand-700"
								: "text-ink-800 hover:bg-ink-50"
						}`}
					>
						<FolderIcon size={16} className="text-ink-400" />
						<span className="font-medium">Raiz (Meus arquivos)</span>
					</button>

					{loading && (
						<div className="flex justify-center py-6"><Spinner /></div>
					)}

					{!loading && folders.map((folder) => (
						<button
							key={folder.id}
							onClick={() => setSelected(folder.id ?? null)}
							className={`flex w-full items-center gap-2.5 rounded-lg px-3 py-2 text-sm transition-colors ${
								selected === folder.id
									? "bg-brand-50 text-brand-700"
									: "text-ink-800 hover:bg-ink-50"
							}`}
						>
							<FolderIcon size={16} className="text-brand-400" />
							{folder.name}
						</button>
					))}
				</div>

				<div className="flex justify-end gap-2 border-t border-ink-100 px-5 py-4">
					<Button variant="ghost" onClick={onClose}>Cancelar</Button>
					<Button onClick={handleConfirm} disabled={submitting}>
						{submitting ? "Movendo..." : "Mover aqui"}
					</Button>
				</div>
			</div>
		</div>
	);
}

export default MoveToDialog;
