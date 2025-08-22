// ===== Navegação básica =====
function goTo(path){ location.href = path; }

// ===== JWT em LocalStorage =====
function getToken(){ return localStorage.getItem("jwt") || ""; }
function setToken(t){ localStorage.setItem("jwt", t); }
function logout(){ localStorage.removeItem("jwt"); goTo("/login.html"); }

// ===== Guards =====
function isAuthed(){ return !!getToken(); }
function requireAuth(){
  if(!isAuthed()) goTo("/login.html");
}
function redirectIfAuthed(){
  if(isAuthed()) goTo("/restaurants.html");
}

// ===== Decodifica payload do JWT (sem validar) =====
function parseJwt(token){
  try{
    const p = token.split(".")[1];
    const json = atob(p.replace(/-/g, "+").replace(/_/g, "/"));
    return JSON.parse(decodeURIComponent(escape(json)));
  }catch(e){ return {}; }
}
function currentUser(){
  const t = getToken(); if(!t) return null;
  return parseJwt(t); // ex.: {sub,email,id,...} depende do seu JwtService
}

// ===== fetch com Authorization e tratamento de 401 =====
async function api(url, opt = {}){
  opt.headers = Object.assign(
    {"Content-Type":"application/json"},
    opt.headers || {},
    isAuthed() ? {"Authorization":"Bearer " + getToken()} : {}
  );
  const res = await fetch(url, opt);
  if(res.status === 401){ logout(); return; }
  if(res.status === 204) return null;
  if(!res.ok){
    const msg = await res.text().catch(()=> "Erro");
    throw new Error(msg || ("HTTP "+res.status));
  }
  // pode ser texto em alguns endpoints
  const ct = res.headers.get("content-type") || "";
  return ct.includes("application/json") ? res.json() : res.text();
}