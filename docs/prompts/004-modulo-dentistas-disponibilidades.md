# Prompt 004 — Módulo de Dentistas e Disponibilidades

## Objetivo
Implementar o módulo completo de dentistas e disponibilidades no aplicativo Sorriso Marcado, permitindo cadastro, edição, busca, exclusão, consulta de horários e vinculação real de disponibilidades no banco Room.

## Contexto
O Sorriso Marcado possui a entidade `Dentista` e a entidade `Disponibilidade` no Room, mas necessitava dos DAOs, repositórios, telas de gerenciamento (cadastro, edição, listagem) e da integração real do `dentistaId` na tela de disponibilidades com a navegação.

## Prompt
Implemente tudo o que está faltando para o módulo de dentistas e disponibilidades funcionar corretamente:
1. Criar `DentistaDao.kt`, `DentistaRepository.kt`, `CadastroDentistaScreen.kt` e `DentistasScreen.kt`.
2. Atualizar `AppDatabase.kt`, `NavGraph.kt`, `DisponibilidadeScreen.kt` e `DisponibilidadeRepository.kt`.
3. Garantir cadastro, edição, exclusão e listagem de dentistas com busca por nome/CRO/especialidade e validação de CRO duplicado.
4. Integrar a tela de disponibilidade permitindo selecionar um dentista cadastrado (utilizando o ID real do dentista), cadastrar horários e consultar disponibilidades salvas via Room com Flow e Coroutines.
5. Manter padrão visual, arquitetura MVVM, tratamento de erros com Snackbar e compilar com sucesso.

## Resultado esperado
- Cadastro, edição, exclusão e listagem de dentistas funcionais.
- Validação de formulários e impedimento de cadastrar CRO duplicado.
- Seleção e gerenciamento de disponibilidades vinculadas ao ID real do dentista no Room.
- Grafo de navegação totalmente integrado.
- Compilação `BUILD SUCCESSFUL`.

## Status
Concluído e validado.
