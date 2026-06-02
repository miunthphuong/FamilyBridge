'use client';

import { useState } from 'react';
import { authApi } from '../../lib/api';

export default function LoginPage() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');

  const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    try {
      const response = await authApi.login({ email, password });
      setMessage('Đăng nhập thành công!');
      console.log(response.data);
    } catch (error) {
      setMessage('Đăng nhập thất bại. Kiểm tra email hoặc mật khẩu.');
    }
  };

  return (
    <main className="page-container">
      <section className="section form-section">
        <h1>Đăng nhập</h1>
        <form onSubmit={handleSubmit} className="form-card">
          <label>
            Email
            <input value={email} onChange={(e) => setEmail(e.target.value)} type="email" required />
          </label>
          <label>
            Mật khẩu
            <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" required />
          </label>
          <button type="submit" className="button">Đăng nhập</button>
          {message && <p className="form-message">{message}</p>}
        </form>
      </section>
    </main>
  );
}
