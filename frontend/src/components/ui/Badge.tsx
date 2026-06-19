import type { ReactNode } from "react";

type BadgeProps = {
	children: ReactNode;
	tone?: "brand" | "neutral";
};

function Badge({ children, tone = "neutral" }: BadgeProps) {
	const toneClasses =
		tone === "brand"
			? "bg-brand-50 text-brand-600"
			: "bg-ink-100 text-ink-600";

	return (
		<span
			className={`inline-flex items-center rounded-full px-2.5 py-0.5 text-xs font-medium ${toneClasses}`}
		>
			{children}
		</span>
	);
}

export default Badge;
