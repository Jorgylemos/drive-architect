import axios from "axios";

// Instância única do axios usada por toda a aplicação.
// Trocar baseURL/headers aqui afeta todas as chamadas de uma vez.
export const api = axios.create({
	baseURL: "http://localhost/api",
});
