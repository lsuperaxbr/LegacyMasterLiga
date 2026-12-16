# Performance — atraso ao salvar resultado (rc01b3)

## Problema
Salvar um resultado apresentava atraso percebido, sem nenhum indicador visual
durante o salvamento. A reconstrução da classificação apagava e regravava a
tabela inteira a cada salvamento, com logs detalhados por partida e por clube,
invalidando todos os observadores e forçando recargas em cascata nas telas.

## Mudanças
- Medição do salvamento no monitor de desempenho existente:
  `results.save_result`, `results.rebuild_standings`,
  `results.duplicate_cleanup` e `results.knockout_advance`.
  Os tempos aparecem na tela administrativa de Desempenho.
- Remoção dos `Log.d` por partida/clube da reconstrução da classificação
  (o log de erro para clube não encontrado foi mantido).
- Escrita diferencial da classificação: grava apenas linhas novas ou
  alteradas e remove apenas clubes que saíram da temporada. Se nada mudou,
  nada é gravado. Regras de pontos e desempate não foram alteradas.
- Estado "salvando" nas telas de Rodadas e de Chaveamento da Copa:
  indicador imediato ao confirmar e bloqueio de salvamento duplo.
- Escudos: configuração memorizada por clube (`remember`) e Regex de leitura
  pré-compiladas, sem recompilar padrões a cada recomposição.
- Versão `1.0.0-rc01b3` (versionCode 43).

## O que não mudou
- Nenhuma regra de negócio, de classificação, de copa, de notícia ou de auditoria.
- Nenhuma migração de banco; Room permanece na mesma versão.
- Nenhuma dependência foi atualizada.
- A limpeza de partidas duplicadas (BUG-RC1-003) continua rodando em todo
  salvamento, agora medida separadamente.

## Como validar no aparelho
1. Instalar o APK rc gerado desta branch.
2. Salvar alguns resultados de liga e de copa.
3. Abrir a tela de Desempenho e conferir `results.save_result` e
   `results.rebuild_standings` (média e máximo).
4. Conferir tabela, notícia gerada e auditoria após cada salvamento.
