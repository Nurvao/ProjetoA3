const slides = document.querySelectorAll('.slide');

let slideAtual = 0;

function mostrarSlide(index) {

    slides.forEach(slide => {
        slide.classList.remove('ativo');
    });

    slides[index].classList.add('ativo');
}

function proximoSlide() {

    slideAtual++;

    if (slideAtual >= slides.length) {
        slideAtual = 0;
    }

    mostrarSlide(slideAtual);
}

function voltarSlide() {

    slideAtual--;

    if (slideAtual < 0) {
        slideAtual = slides.length - 1;
    }

    mostrarSlide(slideAtual);
}

setInterval(() => {
    proximoSlide();
}, 4000);