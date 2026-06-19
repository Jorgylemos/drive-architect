import type { ButtonHTMLAttributes, ReactNode } from "react";

type ButtonVariant = "primary" | "secondary" | "ghost";

type ButtonProps = ButtonHTMLAttributes<HTMLButtonElement> & {
	variant?: ButtonVariant;
	icon?: ReactNode;
};

const variantClasses: Record<ButtonVariant, string> = {
	primary:
		"bg-brand-500 text-white hover:bg-brand-600 active:bg-brand-700 shadow-card",
	secondary:
		"bg-white text-ink-900 border border-ink-100 hover:border-brand-300 hover:text-brand-600",
	ghost: "bg-transparent text-ink-600 hover:bg-ink-100 hover:text-ink-900",
};

function Button({
	variant = "primary",
	icon,
	className = "",
	children,
	...rest
}: ButtonProps) {
	return (
		<button
			className={`inline-flex items-center justify-center gap-2 rounded-lg px-4 py-2 text-sm font-medium transition-colors duration-150 disabled:cursor-not-allowed disabled:opacity-50 ${variantClasses[variant]} ${className}`}
			{...rest}
		>
			{icon}
			{children}
		</button>
	);
}

export default Button;
