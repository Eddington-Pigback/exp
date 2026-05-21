function validateLoginForm() {
    // 获取表单元素
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value.trim();

    // 校验用户名
    if (username === '') {
        alert('请输入用户名！');
        return;
    }

    // 校验密码
    if (password === '') {
        alert('请输入密码！');
        return;
    }

    // 所有校验通过，提交表单到 Servlet
    const form = document.getElementById('loginForm');
    form.action = '/chapter03/login';
    form.method = 'POST';
    form.submit();
}
