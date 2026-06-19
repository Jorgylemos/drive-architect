import { createBrowserRouter } from "react-router-dom";
import HomePage from "../pages/Home";
import FolderPage from "../pages/FolderPage";


const routes = createBrowserRouter([
	{
		path: "/",
		element: <HomePage />,
	},
	{
		path: "/folder",
		element: <FolderPage />,
		children: [
			{
				path: ":id",
				element: <FolderPage />
			}
		]
	}
])

export default routes;
