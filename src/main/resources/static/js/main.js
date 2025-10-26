window.addEventListener("load", () => {
  const fraseEl = document.getElementById("frase");

  const frases = [
    "Inclusão que abraça. Educação que transforma.",
    "Educação que transforma. Inclusão que abraça."
  ];

  if (!fraseEl) return;

  let fraseIndex = 0;
  let i = 0;
  let apagando = false;

  function digitar() {
    const textoAtual = frases[fraseIndex];
    if (!apagando && i < textoAtual.length) {
      fraseEl.textContent += textoAtual.charAt(i);
      i++;
      setTimeout(digitar, 65);
    } else if (i === textoAtual.length && !apagando) {
      apagando = true;
      setTimeout(digitar, 2200);
    } else if (apagando && i > 0) {
      fraseEl.textContent = textoAtual.substring(0, i - 1);
      i--;
      setTimeout(digitar, 35);
    } else {
      apagando = false;
      fraseIndex = (fraseIndex + 1) % frases.length;
      setTimeout(digitar, 800);
    }
  }

  setTimeout(() => {
    fraseEl.style.opacity = "1";
    digitar();
  }, 600);
});
