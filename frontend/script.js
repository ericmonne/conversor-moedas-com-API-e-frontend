document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('converter-form');
    const swapBtn = document.getElementById('swap-btn');
    const baseSelect = document.getElementById('base-currency');
    const targetSelect = document.getElementById('target-currency');
    const amountInput = document.getElementById('amount');
    
    const resultContainer = document.getElementById('result-container');
    const resultContent = document.getElementById('result-content');
    const loader = document.getElementById('loader');
    const rateInfo = document.getElementById('rate-info');
    const finalAmount = document.getElementById('final-amount');
    
    const errorContainer = document.getElementById('error-container');
    const errorMessage = document.getElementById('error-message');

    // Trocar moedas
    swapBtn.addEventListener('click', () => {
        const temp = baseSelect.value;
        baseSelect.value = targetSelect.value;
        targetSelect.value = temp;
        
        // Refaz a consulta caso o resultado já esteja visível
        if (resultContainer.classList.contains('visible')) {
            form.dispatchEvent(new Event('submit'));
        }
    });

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const base = baseSelect.value;
        const target = targetSelect.value;
        const amount = amountInput.value;

        // Resetar UI
        errorContainer.classList.remove('visible');
        resultContainer.classList.add('visible');
        resultContent.style.display = 'none';
        loader.style.display = 'block';

        try {
            // Chama a API Java Local
            const response = await fetch(`/api/convert?base=${base}&target=${target}&amount=${amount}`);
            const data = await response.json();

            if (!response.ok) {
                throw new Error(data.error || 'Falha ao realizar conversão');
            }

            // Atualiza a tela com os resultados
            rateInfo.textContent = `1 ${data.baseCurrency} = ${data.conversionRate.toFixed(4)} ${data.targetCurrency}`;
            
            // Formatação do número
            const formatter = new Intl.NumberFormat('pt-BR', {
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
            });
            
            finalAmount.innerHTML = `${formatter.format(data.conversionResult)} <span class="currency-label">${data.targetCurrency}</span>`;
            
            loader.style.display = 'none';
            resultContent.style.display = 'block';

        } catch (error) {
            console.error('Erro:', error);
            resultContainer.classList.remove('visible');
            errorMessage.textContent = error.message;
            errorContainer.classList.add('visible');
        }
    });
});
