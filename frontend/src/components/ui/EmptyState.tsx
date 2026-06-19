import type { ReactNode } from "react";

type EmptyStateProps = {
	icon?: ReactNode;
	title: string;
	description?: string;
	action?: ReactNode;
};

function EmptyState({ icon, title, description, action }: EmptyStateProps) {
	return (
		<div className="flex flex-col items-center justify-center gap-3 rounded-xl border border-dashed border-ink-200 bg-white/60 px-6 py-16 text-center">
			{icon && (
				<div className="flex h-12 w-12 items-center justify-center rounded-full bg-brand-50 text-brand-500">
					{icon}
				</div>
			)}
			<div className="space-y-1">
				<p className="font-display text-base font-semibold text-ink-900">
					{title}
				</p>
				{description && (
					<p className="text-sm text-ink-400">{description}</p>
				)}
			</div>
			{action}
		</div>
	);
}

export default EmptyState;
