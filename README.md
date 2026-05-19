# 💱 Conversor de Moedas com API

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8+-red?style=for-the-badge&logo=apache-maven&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

**Uma aplicação de conversão de moedas em tempo real com interface web moderna e console**

[Funcionalidades](#-funcionalidades) • [Tecnologias](#-tecnologias) • [Instalação](#-instalação) • [Uso](#-uso) • [Estrutura](#-estrutura)

</div>

---

## 📖 Sobre

O **Conversor de Moedas com API** é uma aplicação Java que permite converter valores entre diferentes moedas utilizando taxas de câmbio em tempo real. A aplicação segue uma arquitetura limpa (Clean Architecture) e oferece duas interfaces de usuário:

- **Interface Web**: Interface moderna e responsiva com design glassmorphism
- **Interface Console**: Interface de linha de comando para conversões rápidas

## ✨ Funcionalidades

- 🔄 **Conversão em tempo real** utilizando taxas de câmbio atualizadas
- 🌐 **Interface Web moderna** com design glassmorphism e animações suaves
- 💻 **Interface Console** para uso via terminal
- 🎨 **Suporte a múltiplas moedas**: USD, EUR, BRL, GBP, JPY, ARS
- 🔒 **API Key segura** via variáveis de ambiente
- 🏗️ **Arquitetura limpa** com separação de camadas
- ✅ **Testes automatizados** com JUnit 5
- 🚀 **Servidor HTTP embutido** (sem necessidade de servidor externo)

## 🛠 Tecnologias

### Backend
- **Java 17** - Linguagem de programação
- **Maven** - Gerenciamento de dependências
- **Gson 2.11.0** - Processamento de JSON
- **JUnit 5.8.1** - Framework de testes
- **Java HTTP Server** - Servidor web embutido

### Frontend
- **HTML5** - Estrutura da página
- **CSS3** - Estilização com Glassmorphism
- **JavaScript (Vanilla)** - Lógica de interação
- **Phosphor Icons** - Biblioteca de ícones
- **Google Fonts (Inter)** - Tipografia

## 📋 Pré-requisitos

- **Java 17** ou superior instalado
- **Maven 3.8+** instalado
- **Chave de API** para o serviço de taxas de câmbio
- Navegador web moderno (para interface web)

## 🚀 Instalação

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/conversorComAPI-br.git
cd conversorComAPI-br
```

### 2. Configure a API Key

A aplicação requer uma chave de API para acessar as taxas de câmbio. Configure a variável de ambiente:

**Windows (PowerShell):**
```powershell
$env:EXCHANGE_API_KEY="sua-chave-aqui"
```

**Windows (CMD):**
```cmd
set EXCHANGE_API_KEY=sua-chave-aqui
```

**Linux/Mac:**
```bash
export EXCHANGE_API_KEY="sua-chave-aqui"
```

**Na IDE (IntelliJ IDEA):**
1. Vá em `Run` → `Edit Configurations`
2. Adicione uma nova variável de ambiente:
   - Nome: `EXCHANGE_API_KEY`
   - Valor: `sua-chave-aqui`

### 3. Compile o projeto

```bash
mvn clean compile
```

### 4. Execute os testes (opcional)

```bash
mvn test
```

## 💻 Uso

### Interface Web

1. Execute a aplicação:
```bash
mvn exec:java -Dexec.mainClass="br.com.alura.conversor.Main"
```

2. Abra seu navegador e acesse:
```
http://localhost:8080
```

3. Utilize a interface para:
   - Selecionar a moeda de origem
   - Selecionar a moeda de destino
   - Informar o valor a converter
   - Clicar em "Converter Agora"
   - Use o botão de swap (⇄) para inverter as moedas

### Interface Console

A interface console será iniciada automaticamente junto com a web. Siga as instruções no terminal para realizar conversões.

### API Endpoint

A aplicação também expõe um endpoint REST para integrações:

```
GET http://localhost:8080/api/convert?base=USD&target=BRL&amount=100
```

**Resposta JSON:**
```json
{
  "baseCurrency": "USD",
  "targetCurrency": "BRL",
  "amount": 100.0,
  "conversionRate": 5.25,
  "conversionResult": 525.0
}
```

## 📁 Estrutura do Projeto

```
conversorComAPI-br/
├── src/
│   └── br/com/alura/conversor/
│       ├── Main.java                          # Ponto de entrada
│       ├── application/
│       │   └── ConvertCurrencyUseCase.java     # Caso de uso de conversão
│       ├── domain/
│       │   ├── model/
│       │   │   └── CurrencyConversion.java    # Modelo de domínio
│       │   └── repository/
│       │       └── ExchangeRateRepository.java # Interface do repositório
│       ├── infrastructure/
│       │   └── api/
│       │       ├── ApiExchangeRateRepository.java  # Implementação da API
│       │       └── dto/
│       │           └── ExchangeRateResponse.java   # DTO de resposta
│       └── presentation/
│           ├── ConsoleApp.java                # Interface console
│           └── WebServerApp.java              # Servidor web
├── frontend/
│   ├── index.html                             # Página principal
│   ├── style.css                              # Estilos
│   └── script.js                              # Lógica frontend
├── test/
│   └── br/com/alura/conversor/
│       ├── application/
│       │   └── ConvertCurrencyUseCaseTest.java
│       └── infrastructure/
│       │   └── api/
│       │       └── dto/
│       │           └── ExchangeRateResponseTest.java
├── pom.xml                                    # Configuração Maven
└── README.md                                  # Este arquivo
```

## 🏗 Arquitetura

O projeto segue os princípios de **Clean Architecture**:

- **Domain Layer**: Contém as regras de negócio e modelos de domínio
- **Application Layer**: Casos de uso e orquestração de fluxos
- **Infrastructure Layer**: Implementações concretas (API, banco de dados, etc.)
- **Presentation Layer**: Interfaces de usuário (Web, Console)

## 🧪 Testes

Execute a suite de testes:

```bash
mvn test
```

Execute testes com cobertura:

```bash
mvn clean test jacoco:report
```

## 📝 Variáveis de Ambiente

| Variável | Descrição | Obrigatório |
|----------|-----------|-------------|
| `EXCHANGE_API_KEY` | Chave de API para serviço de câmbio | Sim |

## 🐛 Troubleshooting

**Erro: "A variável de ambiente EXCHANGE_API_KEY não foi configurada"**
- Certifique-se de configurar a variável de ambiente antes de executar a aplicação

**Erro: "Connection refused" ao acessar http://localhost:8080**
- Verifique se a porta 8080 não está sendo usada por outro aplicativo
- Verifique se o servidor foi iniciado corretamente

**Taxas de câmbio incorretas**
- Verifique se sua API Key é válida e tem créditos disponíveis
- Verifique sua conexão com a internet

## 🤝 Contribuindo

Contribuições são bem-vindas! Por favor:

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`)
4. Push para a branch (`git push origin feature/nova-feature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

Desenvolvido como parte do curso da Alura.

## 🙏 Agradecimentos

- [Alura](https://www.alura.com.br/) - Pela educação de qualidade
- [Exchange Rate API](https://exchangerate-api.com/) - Pelos dados de câmbio
- [Phosphor Icons](https://phosphoricons.com/) - Pelos bonitos ícones 

---

<div align="center">

**⭐ Se este projeto foi útil para você, considere dar uma estrela!**

</div>
