import type { ReactNode } from "react";
import Sidebar from "./Sidebar";

type AppShellProps = {
	children: ReactNode;
};

function AppShell({ children }: AppShellProps) {
	return (
		<div className="flex h-screen w-full bg-ink-50">
			<Sidebar />
			<div className="flex min-w-0 flex-1 flex-col">{children}</div>
		</div>
	);
}

export default AppShell;
