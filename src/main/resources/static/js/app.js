document.addEventListener('DOMContentLoaded', () => {
    console.log('Приложение гостиницы загружено.');

    const cards = document.querySelectorAll('.card');
    cards.forEach(card => {
        card.addEventListener('mouseenter', () => {
            card.classList.add('is-hovered');
        });
        card.addEventListener('mouseleave', () => {
            card.classList.remove('is-hovered');
        });
    });
});
