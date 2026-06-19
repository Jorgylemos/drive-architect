import { Link, useLocation } from "react-router-dom";
import { CloudIcon, FolderIcon } from "../ui/icons";

const navItems = [
	{ label: "Meus arquivos", to: "/", icon: FolderIcon },
];

function Sidebar() {
	const location = useLocation();

	return (
		<aside className="flex h-full w-60 flex-shrink-0 flex-col bg-ink-900 text-ink-200">
			<div className="flex items-center gap-2 px-5 py-5">
				<div className="flex h-8 w-8 items-center justify-center rounded-lg bg-brand-500 text-white">
					<CloudIcon size={18} />
				</div>
				<span className="font-display text-base font-semibold text-white">
					Nimbus
				</span>
			</div>

			<nav className="flex-1 space-y-1 px-3 py-2">
				{navItems.map((item) => {
					const isActive =
						item.to === "/"
							? location.pathname === "/"
							: location.pathname.startsWith(item.to);

					return (
						<Link
							key={item.to}
							to={item.to}
							className={`flex items-center gap-3 rounded-lg px-3 py-2 text-sm font-medium transition-colors ${
								isActive
									? "bg-brand-500/15 text-white"
									: "text-ink-300 hover:bg-white/5 hover:text-white"
							}`}
						>
							<item.icon size={18} />
							{item.label}
						</Link>
					);
				})}
			</nav>

			<div className="border-t border-white/10 px-5 py-4 text-xs text-ink-400">
				Plataforma de armazenamento
			</div>
		</aside>
	);
}

export default Sidebar;
