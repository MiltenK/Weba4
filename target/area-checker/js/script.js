'use strict';
const canvas=document.getElementById('plot'), ctx=canvas.getContext('2d');
const radius=document.getElementById('radiusValue'), xValue=document.getElementById('xValue'), yInput=document.getElementById('yInput'), statusEl=document.getElementById('status');
const allowedR=[1,1.5,2,2.5,3], scale=44, center=250;
const validR=()=>allowedR.includes(Number(radius.value));
const buttons=[...document.querySelectorAll('[data-x]')].filter(e=>e.tagName==='BUTTON');
buttons.forEach(b=>b.onclick=()=> {
    xValue.value=b.dataset.x;
    buttons.forEach(k=>k.setAttribute('aria-pressed',String(k===b)));
});
document.getElementById('pointForm').onsubmit=e=> {
    const y=yInput.value.trim().replace(',','.');
    let error='';
    if(!buttons.some(b=>b.dataset.x===xValue.value))error='Выберите X.';
    else if(!/^-?\d+(?:\.\d+)?$/.test(y)||!(Number(y)>-5&&Number(y)<5))error='Введите Y из интервала (-5; 5).';
    else if(!validR())error='Выберите R.';
    if(error) {
        e.preventDefault();
        statusEl.textContent=error;
    } else yInput.value=y;
};
function draw() {
    ctx.clearRect(0,0,500,500);
    ctx.save();
    ctx.translate(center,center);
    const r=validR()?Number(radius.value):3, a=r*scale;
    ctx.fillStyle=validR()?'#3096ee':'#b9d8f4';
    ctx.beginPath();
    ctx.moveTo(0,0);
    ctx.lineTo(-a/2,0);
    ctx.lineTo(0,-a);
    ctx.closePath();
    ctx.fill();
    ctx.beginPath();
    ctx.moveTo(0,0);
    ctx.arc(0,0,a,Math.PI/2,Math.PI);
    ctx.closePath();
    ctx.fill();
    ctx.fillRect(0,0,a,a);
    ctx.strokeStyle='#222';
    ctx.fillStyle='#222';
    ctx.lineWidth=1.5;
    ctx.beginPath();
    ctx.moveTo(-235,0);
    ctx.lineTo(235,0);
    ctx.lineTo(228,-5);
    ctx.moveTo(235,0);
    ctx.lineTo(228,5);
    ctx.moveTo(0,235);
    ctx.lineTo(0,-235);
    ctx.lineTo(-5,-228);
    ctx.moveTo(0,-235);
    ctx.lineTo(5,-228);
    ctx.stroke();
    ctx.font='13px Arial';
    ctx.fillText('x',235,-10);
    ctx.fillText('y',10,-235);
    [-1,-.5,.5,1].forEach((k,i)=> {
        const v=k*a,l=validR()?String(k*r):['−R','−R/2','R/2','R'][i];
        ctx.beginPath();
        ctx.moveTo(v,-4);
        ctx.lineTo(v,4);
        ctx.moveTo(-4,-v);
        ctx.lineTo(4,-v);
        ctx.stroke();
        ctx.fillText(l,v-12,-9);
        ctx.fillText(l,9,-v+4);
    });
    if(validR())document.querySelectorAll('tr[data-hit]').forEach(p=> {
        if(Number(p.dataset.r)!==r)return;
        ctx.beginPath();
        ctx.arc(Number(p.dataset.x)*scale,-Number(p.dataset.y)*scale,5,0,2*Math.PI);
        ctx.fillStyle=p.dataset.hit==='true'?'#267650':'#b63e48';
        ctx.fill();
        ctx.strokeStyle='white';
        ctx.stroke();
    });
    ctx.restore();
}
radius.onchange=()=> {
    statusEl.textContent='';
    draw();
};
canvas.onclick=e=> {
    if(!validR()) {
        statusEl.textContent='Невозможно определить координаты: выберите R.';
        return;
    }const b=canvas.getBoundingClientRect(),x=((e.clientX-b.left)*500/b.width-center)/scale,y=(center-(e.clientY-b.top)*500/b.height)/scale;
    if(!(x>-5&&x<5&&y>-5&&y<5)) {
        statusEl.textContent='Точка за пределами допустимых координат.';
        return;
    }const f=document.getElementById('graphForm');
    f.elements.x.value=x.toFixed(6);
    f.elements.y.value=y.toFixed(6);
    f.elements.r.value=radius.value;
    f.submit();
};
draw();
