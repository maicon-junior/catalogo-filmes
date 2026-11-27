document.querySelectorAll("input[data-ano]").forEach(function (campo) {
    var minimo = Number(campo.dataset.min || 1888);
    var maximo = Number(campo.dataset.max || new Date().getFullYear() + 2);
    var anoAtual = new Date().getFullYear();
    var POR_PAGINA = 12;

    var caixa = document.createElement("div");
    caixa.className = "campo-ano";
    campo.parentNode.insertBefore(caixa, campo);
    caixa.appendChild(campo);
    campo.autocomplete = "off";

    var botao = document.createElement("button");
    botao.type = "button";
    botao.className = "campo-ano-botao";
    botao.setAttribute("aria-label", "Escolher o ano");
    botao.innerHTML = '<svg viewBox="0 0 20 20" aria-hidden="true"><rect x="3" y="4.5" width="14" height="12" rx="2" fill="none" stroke="currentColor" stroke-width="1.6"/>' +
        '<path d="M3 8.5h14M7 2.8v3.4M13 2.8v3.4" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round"/></svg>';
    caixa.appendChild(botao);

    var painel = document.createElement("div");
    painel.className = "ano-painel";
    painel.hidden = true;
    painel.innerHTML = '<div class="ano-topo">' +
        '<button type="button" class="ano-seta" data-passo="-1" aria-label="Anos anteriores">‹</button>' +
        '<span class="ano-intervalo"></span>' +
        '<button type="button" class="ano-seta" data-passo="1" aria-label="Próximos anos">›</button>' +
        '</div><div class="ano-grade"></div>';
    caixa.appendChild(painel);

    var grade = painel.querySelector(".ano-grade");
    var intervalo = painel.querySelector(".ano-intervalo");
    var inicio;

    function anoDigitado() {
        var ano = Number(campo.value);
        return campo.value.length === 4 && ano >= minimo && ano <= maximo ? ano : null;
    }

    function desenhar() {
        grade.innerHTML = "";
        intervalo.textContent = inicio + " – " + (inicio + POR_PAGINA - 1);
        for (var ano = inicio; ano < inicio + POR_PAGINA; ano++) {
            var item = document.createElement("button");
            item.type = "button";
            item.textContent = ano;
            item.dataset.ano = ano;
            item.disabled = ano < minimo || ano > maximo;
            if (ano === anoDigitado()) item.classList.add("escolhido");
            if (ano === anoAtual) item.classList.add("hoje");
            grade.appendChild(item);
        }
        painel.querySelector('[data-passo="-1"]').disabled = inicio <= minimo;
        painel.querySelector('[data-passo="1"]').disabled = inicio + POR_PAGINA > maximo;
    }

    function abrir() {
        var base = anoDigitado() || anoAtual;
        inicio = base - ((base - minimo) % POR_PAGINA);
        desenhar();
        painel.hidden = false;
        caixa.classList.add("aberto");
    }

    function fechar() {
        painel.hidden = true;
        caixa.classList.remove("aberto");
    }

    campo.addEventListener("input", function () {
        var limpo = campo.value.replace(/\D/g, "").slice(0, 4);
        if (limpo !== campo.value) campo.value = limpo;
        if (!painel.hidden && anoDigitado()) abrir();
    });

    campo.addEventListener("click", abrir);
    botao.addEventListener("click", function () {
        painel.hidden ? abrir() : fechar();
        campo.focus();
    });

    painel.addEventListener("click", function (e) {
        e.preventDefault();
        var seta = e.target.closest(".ano-seta");
        if (seta && !seta.disabled) {
            inicio += Number(seta.dataset.passo) * POR_PAGINA;
            desenhar();
            return;
        }
        var item = e.target.closest("[data-ano]");
        if (item && !item.disabled) {
            campo.value = item.dataset.ano;
            campo.dispatchEvent(new Event("change", { bubbles: true }));
            fechar();
            campo.focus();
        }
    });

    campo.addEventListener("keydown", function (e) {
        if (e.key === "Escape" || e.key === "Tab" || e.key === "Enter") fechar();
    });

    document.addEventListener("click", function (e) {
        if (!caixa.contains(e.target)) fechar();
    });
});
