import { api } from "./client";

// Tudo relacionado à rota /folders fica neste arquivo.
// Para desligar a feature de pastas: delete este arquivo e o componente
// que o importa (veja src/components/folders).

export type FolderProps = {
	id?: string;
	name: string;
	ownerId: string;
	parentId: string | null;
};

export const getFolders = async (): Promise<FolderProps[]> => {
	const res = await api.get<FolderProps[]>("/folders");
	return res.data;
};

export const createFolder = async (data: FolderProps) => {
	const res = await api.post<string>("/folders", data);
	return res.data;
};

export const updateFolder = async (data: FolderProps) => {
	const res = await api.put<string>("/folders", data);
	return res.data;
};

export const renameFolder = async (folderId: string, name: string) => {
	const res = await api.patch<string>(`/folders/${folderId}`, { name });
	return res.data;
};

export const deleteFolder = async (folderId: string) => {
	await api.delete(`/folders/${folderId}`);
};
