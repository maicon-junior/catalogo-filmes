document.querySelectorAll("select").forEach(function (select) {
    var caixa = document.createElement("div");
    caixa.className = "selecao";

    var botao = document.createElement("button");
    botao.type = "button";
    botao.className = "selecao-botao";
    botao.setAttribute("aria-haspopup", "listbox");
    botao.setAttribute("aria-expanded", "false");
    botao.innerHTML = '<span class="selecao-texto"></span>' +
        '<svg viewBox="0 0 20 20" aria-hidden="true"><path d="M5 7.5l5 5 5-5" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"/></svg>';

    var lista = document.createElement("ul");
    lista.className = "selecao-lista";
    lista.setAttribute("role", "listbox");
    lista.hidden = true;

    Array.from(select.options).forEach(function (opcao, i) {
        var item = document.createElement("li");
        item.setAttribute("role", "option");
        item.textContent = opcao.textContent;
        item.dataset.indice = i;
        if (opcao.value === "" && select.required) {
            item.classList.add("vazia");
        }
        lista.appendChild(item);
    });

    select.parentNode.insertBefore(caixa, select);
    caixa.appendChild(botao);
    caixa.appendChild(lista);
    caixa.appendChild(select);
    select.classList.add("selecao-nativo");
    select.tabIndex = -1;

    var itens = lista.querySelectorAll("li");
    var ativo = select.selectedIndex;

    function atualizar() {
        var opcao = select.options[select.selectedIndex];
        var texto = botao.querySelector(".selecao-texto");
        texto.textContent = opcao ? opcao.textContent : "";
        botao.classList.toggle("vazio", select.required && (!opcao || opcao.value === ""));
        itens.forEach(function (item, i) {
            item.setAttribute("aria-selected", i === select.selectedIndex ? "true" : "false");
        });
    }

    function marcar(i) {
        ativo = Math.max(0, Math.min(itens.length - 1, i));
        itens.forEach(function (item, j) {
            item.classList.toggle("ativo", j === ativo);
        });
        itens[ativo].scrollIntoView({ block: "nearest" });
    }

    function abrir() {
        document.querySelectorAll(".selecao.aberta").forEach(function (outra) {
            if (outra !== caixa) {
                outra.fecharLista();
            }
        });
        lista.hidden = false;
        caixa.classList.add("aberta");
        botao.setAttribute("aria-expanded", "true");
        marcar(select.selectedIndex < 0 ? 0 : select.selectedIndex);
    }

    function fechar() {
        lista.hidden = true;
        caixa.classList.remove("aberta");
        botao.setAttribute("aria-expanded", "false");
    }
    caixa.fecharLista = fechar;

    function escolher(i) {
        if (select.selectedIndex !== i) {
            select.selectedIndex = i;
            select.dispatchEvent(new Event("change", { bubbles: true }));
        }
        atualizar();
        fechar();
        botao.focus();
    }

    botao.addEventListener("click", function () {
        lista.hidden ? abrir() : fechar();
    });

    lista.addEventListener("click", function (e) {
        e.preventDefault();
        var item = e.target.closest("li");
        if (item) {
            escolher(Number(item.dataset.indice));
        }
    });

    lista.addEventListener("mousemove", function (e) {
        var item = e.target.closest("li");
        if (item) {
            marcar(Number(item.dataset.indice));
        }
    });

    botao.addEventListener("keydown", function (e) {
        var aberta = !lista.hidden;
        if (e.key === "ArrowDown" || e.key === "ArrowUp") {
            e.preventDefault();
            if (!aberta) {
                abrir();
            } else {
                marcar(ativo + (e.key === "ArrowDown" ? 1 : -1));
            }
        } else if ((e.key === "Enter" || e.key === " ") && aberta) {
            e.preventDefault();
            escolher(ativo);
        } else if (e.key === "Escape" || e.key === "Tab") {
            fechar();
        }
    });

    document.addEventListener("click", function (e) {
        if (!caixa.contains(e.target)) {
            fechar();
        }
    });

    select.addEventListener("invalid", function () {
        caixa.classList.add("invalida");
    });
    select.addEventListener("change", function () {
        caixa.classList.remove("invalida");
    });

    atualizar();
});
