#!/bin/bash

# Verifica se a extensão foi fornecida
if [ -z "$1" ]; then
  echo "Uso: $0 <extensao> [diretorio]"
  echo "Exemplo: $0 js src/"
  exit 1
fi

EXT="$1"
DIR="${2:-.}"

# Executa a busca e contagem de linhas
find "$DIR" -type f -name "*.$EXT" -print0 | xargs -0 wc -l 2>/dev/null