# Nimbus — frontend

Plataforma de armazenamento em nuvem (estilo Google Cloud), feita com React + TypeScript + Vite + Tailwind v4.

## Estrutura

```
src/
  api/                  chamadas HTTP, organizadas por domínio
    client.ts           instância única do axios (baseURL etc.)
    folders.ts          tudo relacionado a /folders
    files.ts            tudo relacionado a /files

  components/
    ui/                 peças de design puras (Button, Badge, Spinner...).
                         Não chamam API, podem ser usadas em qualquer tela.
    layout/             casca da aplicação (Sidebar, Topbar, Breadcrumb, AppShell)
    folders/            feature de pastas — UI + chamadas à api/folders.ts
    files/               feature de arquivos — UI + chamadas à api/files.ts

  pages/                telas, montadas a partir do AppShell + features
  routes/                definição das rotas (react-router-dom)
```

## Removendo uma feature ligada a uma rota de API

Cada feature (`components/folders`, `components/files`) é autocontida: ela só
conversa com seu arquivo correspondente em `api/`. Para desligar uma rota
enquanto ela ainda está em desenvolvimento no backend:

1. Apague a pasta da feature, ex.: `src/components/files`.
2. Apague o arquivo de API correspondente, ex.: `src/api/files.ts`.
3. Remova a linha de import/uso na página que a usava (`FolderPage.tsx` ou
   `Home.tsx` — procure pelos comentários `Para remover a feature...`).

Nenhum outro arquivo depende desses módulos, então a remoção não quebra o
resto da aplicação.
