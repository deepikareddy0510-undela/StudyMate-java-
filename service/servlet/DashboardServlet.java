package service.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/ui/login.html");
            return;
        }

        String username = escapeHtml(String.valueOf(session.getAttribute("username")));
        String context = request.getContextPath();
        response.setContentType("text/html;charset=UTF-8");

        String page = """
<!DOCTYPE html>
<html lang="en"><head>
<meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>StudyMate | Your Study Space</title>
<style>
:root{--coffee:#493326;--brown:#6f4e37;--mocha:#8b684d;--latte:#d8c1a5;--cream:#fbf6ee;--paper:#fffdf9;--ink:#38281f;--muted:#927e6b;--line:#eadfd2;--sage:#e6eddf;--shadow:0 12px 35px #49332612}
*{box-sizing:border-box}body{margin:0;background:var(--cream);color:var(--ink);font-family:"Segoe UI",Arial,sans-serif}button,input,textarea{font:inherit}button{cursor:pointer}.sidebar{position:fixed;inset:0 auto 0 0;width:238px;background:var(--coffee);color:#fff8ef;padding:25px 16px;display:flex;flex-direction:column;z-index:4}.brand{font-size:25px;font-weight:850;padding:0 12px;letter-spacing:-1px}.brand span{color:var(--latte)}.tagline{font-size:12px;color:#d7c6b5;padding:6px 12px 30px}.label{font-size:10px;letter-spacing:2px;color:#cbb7a2;padding:10px 12px}.nav{display:grid;gap:6px}.nav button{border:0;color:#f8efe5;background:transparent;text-align:left;padding:13px 12px;border-radius:12px;display:flex;align-items:center;gap:12px;font-size:14px}.nav button:hover,.nav button.active{background:#76563f}.nav .ico{width:23px;text-align:center;font-size:17px}.side-note{margin-top:auto;background:#59402f;border-radius:15px;padding:15px;font-size:12px;line-height:1.7;color:#f0e1d2}.main{margin-left:238px;padding:27px clamp(18px,3vw,42px);max-width:1700px}.top{display:flex;justify-content:space-between;align-items:center;gap:15px;margin-bottom:24px}.eyebrow{font-size:10px;letter-spacing:2px;color:var(--muted);font-weight:750}.top h1{font-size:clamp(24px,3vw,34px);margin:7px 0 5px;letter-spacing:-1px}.muted{color:var(--muted);font-size:12px}.profile{display:flex;align-items:center;gap:10px;background:var(--paper);border:1px solid var(--line);padding:9px 13px;border-radius:14px;font-size:12px}.avatar{width:35px;height:35px;display:grid;place-items:center;background:var(--latte);border-radius:50%;font-weight:800}.logout{color:var(--brown);font-weight:750;text-decoration:none}.hero{background:linear-gradient(115deg,#e8d5bf,#f7ebdc);border:1px solid #e3cfb8;border-radius:24px;padding:28px 30px;display:flex;align-items:center;justify-content:space-between;gap:20px}.hero h2{font-size:clamp(23px,3vw,32px);margin:8px 0}.hero p{color:#765a43;line-height:1.65;max-width:530px;margin:0 0 18px}.hero-art{font-size:62px}.btn{border:0;border-radius:11px;padding:11px 15px;background:var(--brown);color:white;font-weight:700;font-size:12px}.btn:hover{background:var(--coffee)}.btn.alt{background:#efe3d5;color:var(--brown);border:1px solid #dfcbb5}.btn.small{padding:8px 10px}.stats{display:grid;grid-template-columns:repeat(4,minmax(0,1fr));gap:13px;margin:18px 0 23px}.stat,.panel,.course,.note,.goal,.session{background:var(--paper);border:1px solid var(--line);border-radius:17px;padding:18px}.stat-top{display:flex;justify-content:space-between;color:var(--muted);font-size:12px}.stat-icon{width:36px;height:36px;display:grid;place-items:center;border-radius:12px;background:#f1e5d7;font-size:18px}.stat strong{display:block;font-size:27px;margin:11px 0 4px}.stat small{font-size:11px;color:var(--muted)}.columns{display:grid;grid-template-columns:1.2fr .8fr;gap:16px}.panel{margin-bottom:16px}.panel-head{display:flex;align-items:center;justify-content:space-between;gap:10px;margin-bottom:14px}.panel h3{margin:0;font-size:16px}.task{display:flex;align-items:center;gap:10px;padding:12px 0;border-bottom:1px solid #f0e8df;font-size:13px}.task:last-child{border-bottom:0}.task input{accent-color:var(--brown)}.task span{flex:1}.task.done span{text-decoration:line-through;color:#a89a8c}.quick-grid,.cards{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));gap:11px}.quick{border:1px solid var(--line);background:#fffaf3;border-radius:14px;text-align:left;padding:15px;transition:.18s}.quick:hover{transform:translateY(-2px);box-shadow:var(--shadow)}.quick b{display:block;margin:8px 0 4px;font-size:13px}.quick small{color:var(--muted);font-size:11px}.view{display:none}.view.active{display:block;animation:fade .2s ease}@keyframes fade{from{opacity:.4;transform:translateY(4px)}to{opacity:1;transform:none}}.view-title{display:flex;justify-content:space-between;align-items:end;gap:12px;margin:8px 0 18px}.view-title h2{margin:5px 0;font-size:28px}.view-title p{margin:0;color:var(--muted);font-size:13px}.cards{grid-template-columns:repeat(auto-fit,minmax(210px,1fr));gap:13px}.course h3,.note h3,.goal h3{font-size:15px;margin:12px 0 7px}.course p,.note p,.goal p{font-size:12px;color:var(--muted);line-height:1.6;overflow-wrap:anywhere}.course-icon{font-size:25px}.progress{height:8px;background:#eee3d6;border-radius:20px;overflow:hidden;margin:12px 0}.progress span{height:100%;display:block;background:var(--brown)}.form{background:var(--paper);border:1px solid var(--line);border-radius:17px;padding:19px;margin-bottom:16px}.form h3{margin:0 0 14px}.field{display:grid;gap:6px;margin-bottom:12px}.field label{font-size:12px;font-weight:700;color:var(--brown)}.field input,.field textarea{width:100%;border:1px solid var(--line);background:#fffaf4;border-radius:10px;padding:11px;color:var(--ink);outline:none}.field textarea{min-height:90px;resize:vertical}.field input:focus,.field textarea:focus{border-color:var(--mocha);box-shadow:0 0 0 3px #d8c1a533}.formrow{display:grid;grid-template-columns:1fr 1fr;gap:10px}.empty{padding:26px;text-align:center;color:var(--muted);border:1px dashed var(--line);border-radius:14px;font-size:13px;grid-column:1/-1}.actions{display:flex;gap:7px;margin-top:10px;flex-wrap:wrap}.pill{background:#eee2d3;color:var(--brown);padding:5px 8px;border-radius:20px;font-size:10px;font-weight:750}.session{display:flex;align-items:center;gap:11px;margin-bottom:10px}.session input{accent-color:var(--brown)}.session .details{flex:1}.session strong{font-size:13px}.session small{display:block;color:var(--muted);font-size:11px;margin-top:4px}.toast{position:fixed;bottom:20px;right:20px;background:var(--coffee);color:white;padding:12px 17px;border-radius:12px;box-shadow:var(--shadow);font-size:13px;z-index:10;display:none}footer{text-align:center;padding:24px 0 8px;color:var(--muted);font-size:11px}
@media(max-width:1000px){.sidebar{width:205px}.main{margin-left:205px;padding:22px}.columns{grid-template-columns:1fr}.stats{grid-template-columns:repeat(2,1fr)}}
@media(max-width:680px){.sidebar{position:relative;width:100%;height:auto;padding:16px}.tagline{padding-bottom:12px}.label,.side-note{display:none}.nav{grid-template-columns:repeat(3,1fr)}.nav button{font-size:11px;flex-direction:column;gap:4px;text-align:center;padding:10px 5px}.main{margin:0;padding:17px 13px}.top{align-items:flex-start}.profile .name{display:none}.hero{padding:21px}.hero-art{font-size:42px}.stats{gap:9px}.stat{padding:13px}.stat strong{font-size:23px}.formrow{grid-template-columns:1fr}.view-title{align-items:flex-start;flex-direction:column}}
</style></head>
<body>
<aside class="sidebar">
 <div class="brand">Study<span>Mate</span> ☕</div><div class="tagline">A little space for big dreams</div><div class="label">YOUR STUDY SPACE</div>
 <nav class="nav">
  <button class="active" data-view="home"><span class="ico">⌂</span>Overview</button>
  <button data-view="learning"><span class="ico">📚</span>My Learning</button>
  <button data-view="notes"><span class="ico">📝</span>My Notes</button>
  <button data-view="planner"><span class="ico">🗓️</span>Study Planner</button>
  <button data-view="goals"><span class="ico">🎯</span>My Goals</button>
 </nav>
 <div class="side-note">☕ <b>A gentle reminder</b><br>Progress is progress, no matter how small. Take a breath and keep going.</div>
</aside>
<main class="main">
<header class="top"><div><div class="eyebrow">YOUR PERSONAL STUDY SPACE</div><h1>Welcome back, __USERNAME__ ✨</h1><div class="muted">A calm mind, a warm drink, and one step at a time.</div></div><div class="profile"><div class="avatar">S</div><div class="name"><b>StudyMate</b><br><a class="logout" href="__LOGOUT__">Log out ↗</a></div></div></header>
<section class="view active" id="view-home">
 <div class="hero"><div><div class="eyebrow">A FRESH START, EVERY DAY</div><h2>Your goals, your pace.</h2><p>Make room for curiosity. Plan your time, collect your ideas, and celebrate every little win.</p><button class="btn" data-go="planner">＋ Plan a study session</button></div><div class="hero-art">☕📚</div></div>
 <div class="stats"><div class="stat"><div class="stat-top">My Learning <span class="stat-icon">📚</span></div><strong id="s-courses">3</strong><small>Courses to explore</small></div><div class="stat"><div class="stat-top">Tasks left <span class="stat-icon">✓</span></div><strong id="s-tasks">3</strong><small>Things to finish</small></div><div class="stat"><div class="stat-top">Your notes <span class="stat-icon">📝</span></div><strong id="s-notes">0</strong><small>Ideas you've saved</small></div><div class="stat"><div class="stat-top">Study goals <span class="stat-icon">🎯</span></div><strong id="s-goals">0</strong><small>Goals in progress</small></div></div>
 <div class="columns"><div><section class="panel"><div class="panel-head"><h3>Today's focus ✨</h3><button class="btn alt small" data-go="planner">View planner</button></div><div id="home-tasks"></div><form id="task-form" style="display:flex;gap:8px;margin-top:12px"><input id="task-title" aria-label="New task" placeholder="Add a small task…" required style="min-width:0;flex:1;border:1px solid var(--line);border-radius:10px;padding:10px;background:#fffaf4"><button class="btn">Add</button></form></section><section class="panel"><div class="panel-head"><h3>Coming up</h3><span class="muted">Next sessions</span></div><div id="home-plans"></div></section></div>
 <section class="panel"><div class="panel-head"><h3>Your shortcuts</h3><span class="muted">Jump right in</span></div><div class="quick-grid"><button class="quick" data-go="learning"><span>📚</span><b>My Learning</b><small>Explore your courses</small></button><button class="quick" data-go="notes"><span>📝</span><b>My Notes</b><small>Save a bright idea</small></button><button class="quick" data-go="planner"><span>🗓️</span><b>Study Planner</b><small>Make time for learning</small></button><button class="quick" data-go="goals"><span>🎯</span><b>My Goals</b><small>Keep your why in sight</small></button></div><div style="margin-top:15px;background:var(--sage);padding:15px;border-radius:14px;font-size:12px;line-height:1.6">🌱 <b>Growing at your own pace</b><br>Small, steady steps add up. You've got this.</div></section></div>
</section>
<section class="view" id="view-learning"><div class="view-title"><div><div class="eyebrow">KEEP CURIOUS</div><h2>My Learning 📚</h2><p>Your courses, all in one cosy place.</p></div></div>
 <section class="form"><h3>Add a course</h3><form id="course-form"><div class="formrow"><div class="field"><label for="c-name">Course name</label><input id="c-name" required placeholder="e.g. Java Programming"></div><div class="field"><label for="c-desc">Short description</label><input id="c-desc" placeholder="What are you learning?"></div></div><button class="btn">＋ Save course</button></form></section><div class="cards" id="courses-list"></div></section>
<section class="view" id="view-notes"><div class="view-title"><div><div class="eyebrow">CAPTURE THE LITTLE THINGS</div><h2>My Notes 📝</h2><p>Keep ideas, reminders, and revision points together.</p></div></div>
 <section class="form"><h3 id="note-heading">Create a note</h3><form id="note-form"><input id="note-id" type="hidden"><div class="field"><label for="n-title">Title</label><input id="n-title" required maxlength="90" placeholder="What do you want to remember?"></div><div class="field"><label for="n-body">Your note</label><textarea id="n-body" required placeholder="Write class notes, key concepts, or revision points…"></textarea></div><button class="btn" id="note-submit">Save note</button> <button type="button" class="btn alt" id="note-cancel" hidden>Cancel edit</button></form></section>
 <div class="field"><label for="note-search">Search notes</label><input id="note-search" placeholder="Search by title or text…"></div><div class="cards" id="notes-list"></div></section>
<section class="view" id="view-planner"><div class="view-title"><div><div class="eyebrow">MAKE SPACE FOR YOURSELF</div><h2>Study Planner 🗓️</h2><p>Build a plan that feels doable, not overwhelming.</p></div></div>
 <section class="form"><h3>Plan a study session</h3><form id="plan-form"><div class="formrow"><div class="field"><label for="p-title">Session name</label><input id="p-title" required placeholder="e.g. Revise DBMS"></div><div class="field"><label for="p-subject">Subject</label><input id="p-subject" placeholder="e.g. MCA"></div></div><div class="formrow"><div class="field"><label for="p-date">Date</label><input id="p-date" type="date" required></div><div class="field"><label for="p-time">Time</label><input id="p-time" type="time" required></div></div><button class="btn">＋ Add session</button></form></section><section class="panel"><h3 style="margin-bottom:14px">Your sessions</h3><div id="plans-list"></div></section></section>
<section class="view" id="view-goals"><div class="view-title"><div><div class="eyebrow">ONE STEP AT A TIME</div><h2>My Goals 🎯</h2><p>Turn what you want to do into small wins.</p></div></div>
 <section class="form"><h3>Set a study goal</h3><form id="goal-form"><div class="formrow"><div class="field"><label for="g-title">Your goal</label><input id="g-title" required placeholder="e.g. Practise Java daily"></div><div class="field"><label for="g-target">Target steps</label><input id="g-target" type="number" min="1" max="1000" value="5" required></div></div><button class="btn">＋ Create goal</button></form></section><div class="cards" id="goals-list"></div></section>
<footer>Made for your learning journey · StudyMate 🤎</footer>
</main><div class="toast" id="toast" role="status"></div>
<script>

const $=s=>document.querySelector(s), $$=s=>[...document.querySelectorAll(s)];
const KEY='studymate.v3.'+__USERKEY__;
const id=()=>Date.now().toString(36)+Math.random().toString(36).slice(2,7);
const starter={courses:[{id:id(),name:'Java Programming',desc:'Build confidence through practice.',progress:25,icon:'☕'},{id:id(),name:'Database Systems',desc:'Organise data and master SQL.',progress:40,icon:'🗄️'},{id:id(),name:'Data Structures',desc:'Learn the logic behind algorithms.',progress:20,icon:'🧩'}],tasks:[{id:id(),title:'Review lecture notes',done:false},{id:id(),title:'Practise one coding problem',done:false},{id:id(),title:'Plan tomorrow’s study session',done:false}],notes:[],plans:[],goals:[]};
function load(){try{const x=JSON.parse(localStorage.getItem(KEY));return x&&x.courses?x:starter}catch(e){return starter}}
let d=load();
function safe(x){return String(x).replaceAll('&','&amp;').replaceAll('<','&lt;').replaceAll('>','&gt;').replaceAll('"','&quot;').replaceAll("'","&#39;")}
function toast(msg){let t=$('#toast');t.textContent=msg;t.style.display='block';clearTimeout(window.toastTimer);window.toastTimer=setTimeout(()=>t.style.display='none',2200)}
function save(msg){localStorage.setItem(KEY,JSON.stringify(d));render();if(msg)toast(msg)}
function go(name){$$('.view').forEach(x=>x.classList.toggle('active',x.id==='view-'+name));$$('.nav button').forEach(x=>x.classList.toggle('active',x.dataset.view===name));window.scrollTo({top:0,behavior:'smooth'})}
$$('.nav button').forEach(b=>b.addEventListener('click',()=>go(b.dataset.view)));$$('[data-go]').forEach(b=>b.addEventListener('click',()=>go(b.dataset.go)));
function render(){ $('#s-courses').textContent=d.courses.length;$('#s-tasks').textContent=d.tasks.filter(x=>!x.done).length;$('#s-notes').textContent=d.notes.length;$('#s-goals').textContent=d.goals.filter(x=>x.done<x.target).length;
$('#home-tasks').innerHTML=d.tasks.length?d.tasks.map(t=>`<label class="task ${t.done?'done':''}"><input type="checkbox" data-task="${t.id}" ${t.done?'checked':''}><span>${safe(t.title)}</span><button type="button" class="btn alt small" data-del-task="${t.id}">×</button></label>`).join(''):'<div class="empty">All clear! Add a task for your next little win 🌱</div>';
const upcoming=[...d.plans].filter(x=>!x.done).sort((a,b)=>(a.date+a.time).localeCompare(b.date+b.time)).slice(0,3);$('#home-plans').innerHTML=upcoming.length?upcoming.map(p=>`<div class="session"><div class="details"><strong>${safe(p.title)}</strong><small>${safe(p.date)} · ${safe(p.time)} · ${safe(p.subject||'Study session')}</small></div></div>`).join(''):'<div class="empty">No sessions yet. Plan one when you’re ready.</div>';
$('#courses-list').innerHTML=d.courses.length?d.courses.map(c=>`<article class="course"><div class="course-icon">${safe(c.icon||'📚')}</div><h3>${safe(c.name)}</h3><p>${safe(c.desc||'A little learning every day.')}</p><div class="progress"><span style="width:${c.progress}%"></span></div><div class="muted">${c.progress}% progress</div><div class="actions"><button class="btn small" data-inc-course="${c.id}">＋ 10% progress</button><button class="btn alt small" data-del-course="${c.id}">Remove</button></div></article>`).join(''):'<div class="empty">Add your first course above 📚</div>';
renderNotes();renderPlans();renderGoals()}

function renderNotes(){
  let q = $('#note-search').value.toLowerCase();
  let arr = d.notes.filter(n => (n.title + ' ' + n.body).toLowerCase().includes(q));

  $('#notes-list').innerHTML = arr.length
    ? arr.map(n => `<article class="note">
        <span class="pill">STUDY NOTE</span>
        <h3>${safe(n.title)}</h3>
        <p>${safe(n.body).split(String.fromCharCode(10)).join('<br>')}</p>
        <div class="muted">${safe(n.date)}</div>
        <div class="actions">
          <button class="btn alt small" data-edit-note="${n.id}">Edit</button>
          <button class="btn alt small" data-del-note="${n.id}">Delete</button>
        </div>
      </article>`).join('')
    : '<div class="empty">No notes found. Save a thought before it wanders away 📝</div>';
}

function renderPlans(){let arr=[...d.plans].sort((a,b)=>(a.date+a.time).localeCompare(b.date+b.time));$('#plans-list').innerHTML=arr.length?arr.map(p=>`<div class="session"><input type="checkbox" data-plan="${p.id}" ${p.done?'checked':''} aria-label="Mark session complete"><div class="details"><strong style="${p.done?'text-decoration:line-through;color:#9b8b7b':''}">${safe(p.title)}</strong><small>${safe(p.date)} · ${safe(p.time)} · ${safe(p.subject||'Study session')}</small></div><button class="btn alt small" data-del-plan="${p.id}">Delete</button></div>`).join(''):'<div class="empty">Your calendar is open. Add your first study session above 🗓️</div>'}
function renderGoals(){$('#goals-list').innerHTML=d.goals.length?d.goals.map(g=>`<article class="goal"><div class="course-icon">🎯</div><h3>${safe(g.title)}</h3><p>${g.done} of ${g.target} steps complete · ${g.done>=g.target?'Goal reached!':'In progress'}</p><div class="progress"><span style="width:${Math.min(100,Math.round(g.done/g.target*100))}%"></span></div><div class="actions"><button class="btn small" data-step-goal="${g.id}" ${g.done>=g.target?'disabled':''}>＋ Mark a step</button><button class="btn alt small" data-del-goal="${g.id}">Delete</button></div></article>`).join(''):'<div class="empty">Your goals are waiting here. Start with one small, meaningful goal 🎯</div>'}
$('#task-form').addEventListener('submit',e=>{e.preventDefault();d.tasks.push({id:id(),title:$('#task-title').value.trim(),done:false});e.target.reset();save('Task added!')});
$('#course-form').addEventListener('submit',e=>{e.preventDefault();d.courses.push({id:id(),name:$('#c-name').value.trim(),desc:$('#c-desc').value.trim(),progress:0,icon:'📚'});e.target.reset();save('Course added!')});
$('#note-form').addEventListener('submit',e=>{e.preventDefault();let old=$('#note-id').value;let n={id:old||id(),title:$('#n-title').value.trim(),body:$('#n-body').value.trim(),date:new Date().toLocaleDateString()};if(old)d.notes=d.notes.map(x=>x.id===old?n:x);else d.notes.unshift(n);e.target.reset();$('#note-id').value='';$('#note-heading').textContent='Create a note';$('#note-submit').textContent='Save note';$('#note-cancel').hidden=true;save(old?'Note updated!':'Note saved!')});
$('#note-cancel').addEventListener('click',()=>{$('#note-form').reset();$('#note-id').value='';$('#note-heading').textContent='Create a note';$('#note-submit').textContent='Save note';$('#note-cancel').hidden=true});
$('#note-search').addEventListener('input',renderNotes);
$('#p-date').value=new Date().toISOString().slice(0,10);
$('#plan-form').addEventListener('submit',e=>{e.preventDefault();d.plans.push({id:id(),title:$('#p-title').value.trim(),subject:$('#p-subject').value.trim(),date:$('#p-date').value,time:$('#p-time').value,done:false});e.target.reset();$('#p-date').value=new Date().toISOString().slice(0,10);save('Study session added!')});
$('#goal-form').addEventListener('submit',e=>{e.preventDefault();d.goals.push({id:id(),title:$('#g-title').value.trim(),target:Number($('#g-target').value),done:0});e.target.reset();$('#g-target').value=5;save('Goal created!')});
document.addEventListener('change',e=>{let x=e.target;if(x.dataset.task){let t=d.tasks.find(t=>t.id===x.dataset.task);if(t)t.done=x.checked;save()}if(x.dataset.plan){let p=d.plans.find(p=>p.id===x.dataset.plan);if(p)p.done=x.checked;save()}});
document.addEventListener('click',e=>{let b=e.target.closest('button');if(!b)return;let id;
if(b.dataset.delTask){d.tasks=d.tasks.filter(x=>x.id!==b.dataset.delTask);save('Task removed')}
if(b.dataset.delCourse){d.courses=d.courses.filter(x=>x.id!==b.dataset.delCourse);save('Course removed')}
if(b.dataset.incCourse){let c=d.courses.find(x=>x.id===b.dataset.incCourse);if(c)c.progress=Math.min(100,c.progress+10);save('Progress updated!')}
if(b.dataset.delNote){d.notes=d.notes.filter(x=>x.id!==b.dataset.delNote);save('Note deleted')}
if(b.dataset.editNote){let n=d.notes.find(x=>x.id===b.dataset.editNote);if(n){$('#note-id').value=n.id;$('#n-title').value=n.title;$('#n-body').value=n.body;$('#note-heading').textContent='Edit your note';$('#note-submit').textContent='Update note';$('#note-cancel').hidden=false;window.scrollTo({top:0,behavior:'smooth'})}}
if(b.dataset.delPlan){d.plans=d.plans.filter(x=>x.id!==b.dataset.delPlan);save('Session removed')}
if(b.dataset.stepGoal){let g=d.goals.find(x=>x.id===b.dataset.stepGoal);if(g)g.done=Math.min(g.target,g.done+1);save(g&&g.done>=g.target?'Goal reached! Proud of you!':'A little progress counts!')}
if(b.dataset.delGoal){d.goals=d.goals.filter(x=>x.id!==b.dataset.delGoal);save('Goal removed')}
});
render();
</script></body></html>
""";
        page = page.replace("__USERNAME__", username)
                   .replace("__LOGOUT__", context + "/logout")
                   .replace("__USERKEY__", "\"" + username.replace("\\", "\\\\").replace("\"", "\\\"") + "\"");
        response.getWriter().write(page);
    }

    private static String escapeHtml(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}