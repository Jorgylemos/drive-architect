import { Link } from "react-router-dom";
import { ChevronRightIcon } from "../ui/icons";

export type BreadcrumbItem = {
	label: string;
	to: string;
};

type BreadcrumbProps = {
	items: BreadcrumbItem[];
};

function Breadcrumb({ items }: BreadcrumbProps) {
	return (
		<nav className="flex items-center gap-1.5 text-sm">
			{items.map((item, index) => {
				const isLast = index === items.length - 1;

				return (
					<span key={item.to} className="flex items-center gap-1.5">
						{isLast ? (
							<span className="font-medium text-ink-900">
								{item.label}
							</span>
						) : (
							<Link
								to={item.to}
								className="text-ink-400 hover:text-brand-600"
							>
								{item.label}
							</Link>
						)}
						{!isLast && (
							<ChevronRightIcon size={14} className="text-ink-300" />
						)}
					</span>
				);
			})}
		</nav>
	);
}

export default Breadcrumb;
