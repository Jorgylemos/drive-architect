type IconProps = {
	size?: number;
	className?: string;
};

export function FolderIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="M3 7.5A1.5 1.5 0 0 1 4.5 6h4.379a1.5 1.5 0 0 1 1.06.44l1.122 1.12a1.5 1.5 0 0 0 1.06.44H19.5A1.5 1.5 0 0 1 21 9.5v7A1.5 1.5 0 0 1 19.5 18h-15A1.5 1.5 0 0 1 3 16.5v-9Z"
				fill="currentColor"
			/>
		</svg>
	);
}

export function FileIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="M7 3.5h7.379a1.5 1.5 0 0 1 1.06.44l3.122 3.12a1.5 1.5 0 0 1 .439 1.061V19.5A1.5 1.5 0 0 1 17.5 21h-10A1.5 1.5 0 0 1 6 19.5v-14A1.5 1.5 0 0 1 7 3.5Z"
				stroke="currentColor"
				strokeWidth="1.5"
				strokeLinejoin="round"
			/>
			<path
				d="M14 3.6V7a1.5 1.5 0 0 0 1.5 1.5h3.4"
				stroke="currentColor"
				strokeWidth="1.5"
				strokeLinejoin="round"
			/>
		</svg>
	);
}

export function UploadIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="M12 16V4m0 0 4 4m-4-4-4 4"
				stroke="currentColor"
				strokeWidth="1.6"
				strokeLinecap="round"
				strokeLinejoin="round"
			/>
			<path
				d="M4 16v2.5A1.5 1.5 0 0 0 5.5 20h13a1.5 1.5 0 0 0 1.5-1.5V16"
				stroke="currentColor"
				strokeWidth="1.6"
				strokeLinecap="round"
				strokeLinejoin="round"
			/>
		</svg>
	);
}

export function PlusIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="M12 5v14M5 12h14"
				stroke="currentColor"
				strokeWidth="1.8"
				strokeLinecap="round"
			/>
		</svg>
	);
}

export function DownloadIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="M12 4v12m0 0-4-4m4 4 4-4"
				stroke="currentColor"
				strokeWidth="1.6"
				strokeLinecap="round"
				strokeLinejoin="round"
			/>
			<path
				d="M4 18v1.5A1.5 1.5 0 0 0 5.5 21h13a1.5 1.5 0 0 0 1.5-1.5V18"
				stroke="currentColor"
				strokeWidth="1.6"
				strokeLinecap="round"
				strokeLinejoin="round"
			/>
		</svg>
	);
}

export function ChevronRightIcon({ size = 16, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="m9 6 6 6-6 6"
				stroke="currentColor"
				strokeWidth="1.8"
				strokeLinecap="round"
				strokeLinejoin="round"
			/>
		</svg>
	);
}

export function EditIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg width={size} height={size} viewBox="0 0 24 24" fill="none" className={className}>
			<path
				d="M15.232 5.232 18.768 8.768M4 20h3.75L18.5 9.25a2.652 2.652 0 0 0-3.75-3.75L4 16.25V20Z"
				stroke="currentColor" strokeWidth="1.6" strokeLinecap="round" strokeLinejoin="round"
			/>
		</svg>
	);
}

export function TrashIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg width={size} height={size} viewBox="0 0 24 24" fill="none" className={className}>
			<path
				d="M3 6h18M8 6V4h8v2M19 6l-1 14H6L5 6"
				stroke="currentColor" strokeWidth="1.6" strokeLinecap="round" strokeLinejoin="round"
			/>
			<path d="M10 11v5M14 11v5" stroke="currentColor" strokeWidth="1.6" strokeLinecap="round"/>
		</svg>
	);
}

export function MoveIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg width={size} height={size} viewBox="0 0 24 24" fill="none" className={className}>
			<path
				d="M5 12h14M14 7l5 5-5 5"
				stroke="currentColor" strokeWidth="1.6" strokeLinecap="round" strokeLinejoin="round"
			/>
		</svg>
	);
}

export function MoreVerticalIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg width={size} height={size} viewBox="0 0 24 24" fill="none" className={className}>
			<circle cx="12" cy="5" r="1.2" fill="currentColor"/>
			<circle cx="12" cy="12" r="1.2" fill="currentColor"/>
			<circle cx="12" cy="19" r="1.2" fill="currentColor"/>
		</svg>
	);
}

export function CloudIcon({ size = 20, className = "" }: IconProps) {
	return (
		<svg
			width={size}
			height={size}
			viewBox="0 0 24 24"
			fill="none"
			className={className}
		>
			<path
				d="M7.5 18a4 4 0 0 1-.5-7.97A5 5 0 0 1 16.7 9.06 4.25 4.25 0 0 1 16.25 18H7.5Z"
				stroke="currentColor"
				strokeWidth="1.6"
				strokeLinejoin="round"
			/>
		</svg>
	);
}
