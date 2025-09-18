<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>

<style>
  :root{
    --bg: #f3f4f6;          /* light gray background */
  --card: #ffffff;        /* white card */
  --muted: #4b5563;       /* gray-700 for subtext */
  --text: #000000;        /* black text */
  --accent: #2563eb;      /* blue-600 */
  --accent-2: #1d4ed8;    /* blue-700 */
  --success: #16a34a;     /* green-600 */
  --error: #dc2626;       /* red-600 */
  --ring: rgba(37,99,235,.35);
  --radius: 16px;
  --gap: 14px;
  }

  * { box-sizing: border-box; }
  html, body { height: 100%; }
  body{
    margin:0;
    background: radial-gradient(1200px 800px at 70% -10%, #1f2937 0%, var(--bg) 60%);
    color: var(--text);
    font-family: system-ui, -apple-system, Segoe UI, Roboto, "Helvetica Neue", Arial, "Noto Sans", "Liberation Sans", sans-serif;
    display:flex; align-items:center; justify-content:center; padding:24px;
  }

  .card{
    width: 100%;
    max-width: 460px;
    background: linear-gradient(180deg, rgba(255,255,255,0.02), rgba(255,255,255,0.01)) , var(--card);
    border: 1px solid rgba(255,255,255,0.06);
    border-radius: var(--radius);
    box-shadow: 0 10px 30px rgba(0,0,0,.35), inset 0 1px rgba(255,255,255,.05);
    padding: 28px;
    backdrop-filter: blur(6px);
  }

  h1{
    margin:0 0 6px;
    font-size: 1.5rem;
    letter-spacing: .2px;
  }

  .sub{
    margin:0 0 18px;
    color: var(--muted);
    font-size:.95rem;
  }

  form{
    display:grid;
    gap: var(--gap);
    margin-top: 10px;
  }

  label{
    font-size:.9rem;
    color: var(--text);
  }

  .field{
    display:grid;
    gap:8px;
  }

  input[type="text"],
  input[type="number"]{
    width:100%;
    padding: 12px 14px;
    border-radius: 12px;
    border: 1px solid rgba(255,255,255,0.08);
    background: rgba(255,255,255,0.03);
    color: var(--text);
    outline: none;
    transition: border-color .15s ease, box-shadow .15s ease, background .15s ease;
  }

  input::placeholder{ color: #9aa0a6; }

  input:focus{
    border-color: var(--accent);
    box-shadow: 0 0 0 4px var(--ring);
    background: rgba(255,255,255,0.05);
  }

  .actions{
    margin-top: 6px;
  }

  .btn{
    width:100%;
    padding: 12px 16px;
    border: 0;
    border-radius: 12px;
    background: linear-gradient(180deg, var(--accent), var(--accent-2));
    color: white;
    font-weight: 600;
    cursor: pointer;
    transition: transform .06s ease, filter .2s ease;
  }
  .btn:hover{ filter: brightness(1.05); }
  .btn:active{ transform: translateY(1px); }

  /* Alerts */
  .alert{
    margin: 8px 0 0;
    padding: 10px 12px;
    border-radius: 10px;
    font-size: .9rem;
    line-height: 1.3;
    border: 1px solid transparent;
  }
  .alert.success{ background: rgba(22,163,74,.12); border-color: rgba(22,163,74,.35); color: #bbf7d0; }
  .alert.error{   background: rgba(239,68,68,.12); border-color: rgba(239,68,68,.35); color: #fecaca; }

  /* hide alerts if empty (when no msg set) */
  .alert:empty{ display:none; }

  /* Small screens */
  @media (max-width: 420px){
    .card{ padding: 22px; border-radius: 14px; }
  }
</style>
</head>
<body>

  <div class="card">
    <h1>Registration Form</h1>
    <p class="sub">Create a new user below.</p>

    <!-- Server messages (auto-hidden if empty) -->
    <p class="alert success">${sucessMsg}</p>
    <p class="alert error">${errMsg}</p>

    <form action="addUser" method="post" novalidate>
      <div class="field">
        <label for="id">ID</label>
        <input id="id" type="text" name="id" placeholder="Enter Id" required>
      </div>

      <div class="field">
        <label for="name">Name</label>
        <input id="name" type="text" name="name" placeholder="Enter Name" required>
      </div>

      <div class="field">
        <label for="sal">Salary</label>
        <input id="sal" type="number" name="sal" placeholder="Enter Salary" min="0" step="0.01" required>
      </div>

      <div class="actions">
        <button class="btn" type="submit">Register</button>
      </div>
    </form>
  </div>

</body>
</html>
