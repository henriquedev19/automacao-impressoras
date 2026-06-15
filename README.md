# Automação de Impressoras em Java

Projeto desenvolvido na **UNASP** (Análise e Desenvolvimento de Sistemas) para automação de impressoras térmicas Elgin utilizando Java + JNA.

## Funcionalidades
- Configuração e conexão com impressora
- Impressão de texto, QR Code e Código de Barras
- Impressão de XML SAT e Cancelamento SAT
- Abertura de gaveta
- Sinal sonoro e corte de papel

## Tecnologias
- Java 17
- Maven
- JNA (Java Native Access)
- DLL nativa Elgin

## Como Executar
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="Main"
