import { useEffect, useRef, type ReactNode } from "react";
import { createPortal } from "react-dom";

export type ContextMenuItem = {
	label: string;
	icon?: ReactNode;
	onClick: () => void;
	danger?: boolean;
	separator?: boolean;
};

type ContextMenuProps = {
	x: number;
	y: number;
	items: ContextMenuItem[];
	onClose: () => void;
};

/**
 * Menu de contexto genérico posicionado pelas coordenadas do evento
 * de clique direito. Renderizado em portal para escapar de overflow:hidden.
 *
 * Para usar: guarde { x, y } no estado ao capturar onContextMenu e
 * renderize <ContextMenu> quando o estado não for null.
 */
function ContextMenu({ x, y, items, onClose }: ContextMenuProps) {
	const menuRef = useRef<HTMLDivElement>(null);

	// Ajusta a posição para não sair da janela
	const safeX = Math.min(x, window.innerWidth - 200);
	const safeY = Math.min(y, window.innerHeight - items.length * 40 - 16);

	useEffect(() => {
		const handleKey = (e: KeyboardEvent) => {
			if (e.key === "Escape") onClose();
		};
		const handleScroll = () => onClose();

		document.addEventListener("keydown", handleKey);
		window.addEventListener("scroll", handleScroll, true);
		return () => {
			document.removeEventListener("keydown", handleKey);
			window.removeEventListener("scroll", handleScroll, true);
		};
	}, [onClose]);

	useEffect(() => {
		// Foca o menu para capturar Escape imediatamente
		menuRef.current?.focus();
	}, []);

	return createPortal(
		<>
			{/* overlay invisível para fechar ao clicar fora */}
			<div
				className="fixed inset-0 z-40"
				onMouseDown={onClose}
				onContextMenu={(e) => { e.preventDefault(); onClose(); }}
			/>
			<div
				ref={menuRef}
				role="menu"
				tabIndex={-1}
				style={{ left: safeX, top: safeY }}
				className="fixed z-50 min-w-44 rounded-xl border border-ink-100 bg-white py-1.5 shadow-card-hover outline-none"
			>
				{items.map((item, i) => (
					<div key={i}>
						{item.separator && i > 0 && (
							<div className="my-1 border-t border-ink-100" />
						)}
						<button
							role="menuitem"
							onMouseDown={(e) => {
								e.stopPropagation();
								onClose();
								item.onClick();
							}}
							className={`flex w-full items-center gap-2.5 px-3.5 py-2 text-left text-sm transition-colors ${
								item.danger
									? "text-red-600 hover:bg-red-50"
									: "text-ink-800 hover:bg-ink-50"
							}`}
						>
							{item.icon && (
								<span className="flex-shrink-0 opacity-60">{item.icon}</span>
							)}
							{item.label}
						</button>
					</div>
				))}
			</div>
		</>,
		document.body,
	);
}

export default ContextMenu;
