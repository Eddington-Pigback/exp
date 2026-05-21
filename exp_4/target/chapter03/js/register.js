function validateForm() {
    // 获取表单元素
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value.trim();
    const gender = document.querySelector('input[name="gender"]:checked');
    const styles = document.querySelectorAll('input[name="style"]:checked');
    const phone = document.getElementById('phone').value.trim();
    const address = document.getElementById('address').value.trim();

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

    // 校验性别
    if (!gender) {
        alert('请选择性别！');
        return;
    }

    // 校验风格（至少选择一个）
    if (styles.length === 0) {
        alert('请至少选择一个服装风格！');
        return;
    }

    // 校验手机号
    if (phone === '') {
        alert('请输入手机号！');
        return;
    }

    // 校验收货地址
    if (address === '') {
        alert('请输入收货地址！');
        return;
    }

    // 所有校验通过，提交表单到 Servlet
    const form = document.getElementById('registerForm');
    form.action = '/chapter03/register';
    form.method = 'POST';
    form.submit();
}
