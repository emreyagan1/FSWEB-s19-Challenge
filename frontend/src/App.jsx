import {useEffect,useState} from 'react';
const API='http://localhost:3000';
export default function App(){
 const [mode,setMode]=useState('login'),[username,setUsername]=useState(''),[email,setEmail]=useState(''),[password,setPassword]=useState('');
 const [content,setContent]=useState(''),[user,setUser]=useState(null),[auth,setAuth]=useState(''),[tweets,setTweets]=useState([]),[message,setMessage]=useState(''),[busy,setBusy]=useState(false);
 async function api(path,options={},credentials=auth){
  const response=await fetch(API+path,{...options,headers:{'Content-Type':'application/json',...(credentials?{Authorization:credentials}:{}),...(options.headers||{})}});
  const raw=await response.text();let data=null;try{data=raw?JSON.parse(raw):null;}catch{data=raw;}
  if(!response.ok)throw new Error(data?.message||data||'Request failed');return data;
 }
 async function submitAuth(e){
  e.preventDefault();setBusy(true);setMessage('');
  try{
   if(mode==='register')await api('/register',{method:'POST',body:JSON.stringify({username,email,password})},'');
   const basic='Basic '+btoa(email+':'+password);
   const data=await api('/login',{method:'POST',body:JSON.stringify({email,password})},'');
   setAuth(basic);setUser(data);setMessage('Giriş başarılı');
  }catch(err){setMessage(err.message);}finally{setBusy(false);}
 }
 async function loadTweets(userId=user?.id,credentials=auth){
  if(!userId||!credentials)return;
  try{const data=await api('/tweet/findByUserId?userId='+userId,{},credentials);setTweets(data);}
  catch(err){setMessage(err.message);}
 }
 useEffect(()=>{if(user&&auth)loadTweets(user.id,auth);},[user,auth]);
 async function createTweet(e){
  e.preventDefault();try{await api('/tweet',{method:'POST',body:JSON.stringify({content})});setContent('');await loadTweets();setMessage('Tweet oluşturuldu');}
  catch(err){setMessage(err.message);}
 }
 async function deleteTweet(id){
  if(!window.confirm('Bu tweeti silmek istiyor musun?'))return;
  try{await api('/tweet/'+id,{method:'DELETE'});await loadTweets();setMessage('Tweet silindi');}catch(err){setMessage(err.message);}
 }
 async function logout(){setUser(null);setAuth('');setTweets([]);setPassword('');setMessage('Çıkış yapıldı');}
 return <main className="shell">
  <header><div className="brand">chirp<span>.</span></div><p>Twitter API · Spring Boot + PostgreSQL</p></header>
  {!user?<section className="panel auth-panel">
   <h1>{mode==='login'?'Tekrar merhaba':'Hesap oluştur'}</h1><p className="muted">Tweetlerini paylaşmak için giriş yap.</p>
   <form onSubmit={submitAuth}>
    {mode==='register'&&<label>Kullanıcı adı<input value={username} onChange={e=>setUsername(e.target.value)} minLength="2" maxLength="40" required/></label>}
    <label>E-posta<input type="email" value={email} onChange={e=>setEmail(e.target.value)} required/></label>
    <label>Şifre<input type="password" value={password} onChange={e=>setPassword(e.target.value)} minLength="8" required/></label>
    <button disabled={busy}>{busy?'İşleniyor…':mode==='login'?'Giriş yap':'Kayıt ol'}</button>
   </form>
   <button className="link-button" onClick={()=>setMode(mode==='login'?'register':'login')}>{mode==='login'?'Hesabın yok mu? Kayıt ol':'Zaten hesabın var mı? Giriş yap'}</button>
  </section>:<section className="feed">
   <div className="welcome panel"><div><h1>Merhaba, {user.username}</h1><p className="muted">{user.email}</p></div><button className="secondary" onClick={logout}>Çıkış</button></div>
   <form className="composer panel" onSubmit={createTweet}><textarea value={content} onChange={e=>setContent(e.target.value)} placeholder="Neler oluyor?" maxLength="280" required/><div className="compose-footer"><span>{content.length}/280</span><button disabled={!content.trim()}>Tweetle</button></div></form>
   <div className="feed-heading"><h2>Tweetlerin</h2><button className="secondary" onClick={()=>loadTweets()}>Yenile</button></div>
   {tweets.length===0?<div className="panel empty">Henüz tweet yok. İlk tweetini paylaş!</div>:tweets.map(t=><article className="panel tweet" key={t.id}>
    <div className="avatar">{t.username?.[0]?.toUpperCase()||'U'}</div><div className="tweet-body">
     <div className="tweet-meta"><strong>{t.username}</strong><span>#{t.id}</span></div><p>{t.content}</p>
     <div className="stats"><span>♡ {t.likes}</span><span>▢ {t.comments}</span><span>⟳ {t.retweets}</span>{t.userId===user.id&&<button className="delete-button" onClick={()=>deleteTweet(t.id)}>Sil</button>}</div>
    </div></article>)}
  </section>}
  {message&&<div className="notice" role="status">{message}</div>}<footer>Built with Spring Boot · React · PostgreSQL</footer>
 </main>;
}