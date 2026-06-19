import { useState, type FormEvent } from "react";
import Button from "./Button";

type RenameDialogProps = {
	open: boolean;
	initialName?: string | null;
	title?: string;
	onClose: () => void;
	onConfirm: (newName: string) => Promise<void>;
};

function RenameDialog({
	open,
	initialName,
	title = "Renomear",
	onClose,
	onConfirm,
}: RenameDialogProps) {
	const [name, setName] = useState(initialName ?? "");
	const [submitting, setSubmitting] = useState(false);
	const [error, setError] = useState<string | null>(null);

	if (!open) return null;

	const handleSubmit = async (e: FormEvent) => {
		e.preventDefault();
		const trimmed = name.trim();
		if (!trimmed || trimmed === initialName) { onClose(); return; }
		setSubmitting(true);
		setError(null);
		try {
			await onConfirm(trimmed);
			onClose();
		} catch {
			setError("Não foi possível renomear. Tente novamente.");
		} finally {
			setSubmitting(false);
		}
	};

	return (
		<div className="fixed inset-0 z-50 flex items-center justify-center bg-ink-900/40 px-4">
			<div className="w-full max-w-sm rounded-xl bg-white p-6 shadow-card-hover">
				<h2 className="font-display text-lg font-semibold text-ink-900">{title}</h2>
				<form onSubmit={handleSubmit} className="mt-4 space-y-3">
					<input
						autoFocus
						value={name}
						onChange={(e) => setName(e.target.value)}
						className="w-full rounded-lg border border-ink-100 px-3 py-2 text-sm text-ink-900 outline-none focus:border-brand-400 focus:ring-2 focus:ring-brand-100"
					/>
					{error && <p className="text-sm text-red-600">{error}</p>}
					<div className="flex justify-end gap-2 pt-1">
						<Button type="button" variant="ghost" onClick={onClose}>Cancelar</Button>
						<Button type="submit" disabled={submitting || !name.trim()}>
							{submitting ? "Salvando..." : "Salvar"}
						</Button>
					</div>
				</form>
			</div>
		</div>
	);
}

export default RenameDialog;
