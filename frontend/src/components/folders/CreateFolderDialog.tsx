import { useState, type FormEvent } from "react";
import Button from "../ui/Button";
import { createFolder } from "../../api/folders";

type CreateFolderDialogProps = {
	parentId: string | null;
	ownerId: string;
	open: boolean;
	onClose: () => void;
	onCreated: () => void;
};

function CreateFolderDialog({
	parentId,
	ownerId,
	open,
	onClose,
	onCreated,
}: CreateFolderDialogProps) {
	const [name, setName] = useState("");
	const [submitting, setSubmitting] = useState(false);
	const [error, setError] = useState<string | null>(null);

	if (!open) return null;

	const handleSubmit = async (event: FormEvent) => {
		event.preventDefault();
		if (!name.trim()) return;

		setSubmitting(true);
		setError(null);

		try {
			await createFolder({ name: name.trim(), ownerId, parentId });
			setName("");
			onCreated();
			onClose();
		} catch {
			setError("Não foi possível criar a pasta. Tente novamente.");
		} finally {
			setSubmitting(false);
		}
	};

	return (
		<div className="fixed inset-0 z-50 flex items-center justify-center bg-ink-900/40 px-4">
			<div className="w-full max-w-sm rounded-xl bg-white p-6 shadow-card-hover">
				<h2 className="font-display text-lg font-semibold text-ink-900">
					Nova pasta
				</h2>
				<p className="mt-1 text-sm text-ink-400">
					Dê um nome para organizar seus arquivos.
				</p>

				<form onSubmit={handleSubmit} className="mt-4 space-y-3">
					<input
						autoFocus
						value={name}
						onChange={(event) => setName(event.target.value)}
						placeholder="Nome da pasta"
						className="w-full rounded-lg border border-ink-100 px-3 py-2 text-sm text-ink-900 outline-none focus:border-brand-400 focus:ring-2 focus:ring-brand-100"
					/>

					{error && <p className="text-sm text-red-600">{error}</p>}

					<div className="flex justify-end gap-2 pt-2">
						<Button type="button" variant="ghost" onClick={onClose}>
							Cancelar
						</Button>
						<Button type="submit" disabled={submitting || !name.trim()}>
							{submitting ? "Criando..." : "Criar pasta"}
						</Button>
					</div>
				</form>
			</div>
		</div>
	);
}

export default CreateFolderDialog;
