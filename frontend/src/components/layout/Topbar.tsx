import type { ReactNode } from "react";
import Breadcrumb, { type BreadcrumbItem } from "./Breadcrumb";

type TopbarProps = {
	breadcrumb: BreadcrumbItem[];
	actions?: ReactNode;
};

function Topbar({ breadcrumb, actions }: TopbarProps) {
	return (
		<header className="flex items-center justify-between border-b border-ink-100 bg-white px-6 py-4">
			<Breadcrumb items={breadcrumb} />
			{actions && <div className="flex items-center gap-2">{actions}</div>}
		</header>
	);
}

export default Topbar;
