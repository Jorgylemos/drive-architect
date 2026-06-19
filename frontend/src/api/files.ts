import axios from "axios";
import { api } from "./client";

export type FileProps = {
	id?: string;
	ownerId?: string | null;
	folderId?: string | null;
	filename?: string | null;
	mimeType?: string;
	size?: number;
	status?: string;
};

/**
 * Resposta do backend ao criar um arquivo.
 *
 * ATENÇÃO: o FilesController atual devolve a presigned URL como String plana
 * (ResponseEntity<String>), não como JSON estruturado.
 * Quando o backend for atualizado para devolver { fileId, presignedUrl },
 * troque CreateFileResponse para o tipo abaixo e ajuste createFileMeta.
 *
 * Tipo futuro (quando o backend evoluir):
 *   export type CreateFileResponse = { fileId: string; presignedUrl: string };
 */
export type CreateFileResponse = string; // presigned URL pura

export const getFiles = async (): Promise<FileProps[]> => {
	const res = await api.get<FileProps[]>("/files");
	return res.data;
};

/**
 * Passo 1 — POST /files com os metadados.
 * O backend salva o registro no banco e devolve a presigned URL do S3
 * como string plana no corpo da resposta (HTTP 201).
 */
export const createFileMeta = async (data: FileProps): Promise<string> => {
	// O backend retorna ResponseEntity<String> — a URL vem como texto puro,
	// não como JSON. Por isso usamos responseType: "text" para evitar que
	// o axios tente fazer JSON.parse() e quebre.
	const res = await api.post<string>("/files", data, {
		responseType: "text",
	});
	return res.data; // já é a presigned URL
};

/**
 * Passo 2 — PUT direto para o S3 usando a presigned URL.
 * Usa instância limpa do axios (sem headers de autenticação da API)
 * para não invalidar a assinatura da URL.
 */
export const uploadToS3 = async (
	presignedUrl: string,
	file: File,
	onProgress?: (percent: number) => void,
): Promise<void> => {
	await axios.put(presignedUrl, file, {
		headers: { "Content-Type": file.type },
		onUploadProgress: (evt) => {
			if (evt.total && onProgress) {
				onProgress(Math.round((evt.loaded * 100) / evt.total));
			}
		},
	});
};

/**
 * Fluxo completo: metadados → presigned URL → upload S3.
 *
 * Retorna a presigned URL recebida (útil para debug).
 * Quando o backend evoluir e devolver fileId junto, ajuste aqui.
 */
export const uploadFile = async (
	data: FileProps,
	file: File,
	onProgress?: (percent: number) => void,
): Promise<void> => {
	const presignedUrl = await createFileMeta(data);
	await uploadToS3(presignedUrl, file, onProgress);
};

export const moveFile = async (fileId: string, folderId: string | null) => {
	const res = await api.put<string>(`/files/${fileId}`, { folderId });
	return res.data;
};

export const renameFile = async (fileId: string, name: string) => {
	const res = await api.patch<string>(`/files/${fileId}`, { name });
	return res.data;
};

export const deleteFile = async (fileId: string) => {
	await api.delete(`/files/${fileId}`);
};

export const downloadFileUrl = (fileId: string) =>
	`${api.defaults.baseURL}/files/${fileId}/download`;

export const getFileChanges = async (since: string) => {
	const res = await api.get<string>("/files/changes", { params: { since } });
	return res.data;
};
