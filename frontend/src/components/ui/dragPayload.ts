// Formato compartilhado do payload transportado pelo drag and drop.
// Mantido aqui (em ui/) por ser puramente estrutural — nenhuma feature
// de API depende deste arquivo para funcionar, só para tipar o payload.

export type DragPayload = {
	kind: "folder" | "file";
	id: string;
};

const MIME_TYPE = "application/x-nimbus-item";

export function setDragPayload(event: React.DragEvent, payload: DragPayload) {
	event.dataTransfer.setData(MIME_TYPE, JSON.stringify(payload));
	event.dataTransfer.effectAllowed = "move";
}

export function readDragPayload(event: React.DragEvent): DragPayload | null {
	const raw = event.dataTransfer.getData(MIME_TYPE);
	if (!raw) return null;
	try {
		return JSON.parse(raw) as DragPayload;
	} catch {
		return null;
	}
}

export function hasDragPayload(event: React.DragEvent) {
	return event.dataTransfer.types.includes(MIME_TYPE);
}
