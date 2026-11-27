document.querySelectorAll("form.carregando").forEach(function (form) {
    form.addEventListener("submit", function () {
        var botao = form.querySelector("button[type=submit]");
        if (botao) {
            botao.disabled = true;
            botao.textContent = form.dataset.texto || "A IA está pensando...";
        }
    });
});

document.querySelectorAll(".sugestao").forEach(function (botao) {
    botao.addEventListener("click", function () {
        var campo = document.querySelector("textarea[name=pergunta]");
        campo.value = botao.textContent;
        campo.focus();
    });
});
