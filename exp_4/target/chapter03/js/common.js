window.addEventListener('DOMContentLoaded', function() {
    const visitCountEl = document.getElementById('visitCount');
    if (visitCountEl) {
        fetch('/chapter03/visitCount')
            .then(response => response.text())
            .then(count => {
                visitCountEl.textContent = count;
            })
            .catch(error => {
                console.error('获取访问量失败:', error);
            });
    }
})