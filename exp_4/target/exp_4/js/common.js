window.addEventListener('DOMContentLoaded', function() {
    fetch('/chapter03/visitCount')
        .then(response => response.text())
        .then(count => {
            document.getElementById('visitCount').textContent = count;
        })
        .catch(error => {
            console.error('获取访问量失败:', error);
        });
})