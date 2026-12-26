from flask import Flask, request, jsonify, render_template_string

app = Flask(__name__)

PAGE = """
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
body { background:#0a0f1c; color:white; font-family:Arial; padding:20px; }
h2 { text-align:center; margin-top:35px; }
#chat { height:65vh; overflow:auto; margin-top:25px; }
.msg { padding:13px; margin:10px 0; border-radius:12px; background:#202a3c; }
.user { background:#263e65; text-align:right; }
form { display:flex; gap:8px; position:fixed; bottom:25px; left:15px; right:15px; }
input { flex:1; padding:14px; border-radius:12px; border:0; }
button { padding:14px; border:0; border-radius:12px; background:#3978db; color:white; }
</style>
</head>
<body>
<h2>MINI ALAN</h2>
<div id="chat"><div class="msg">Hello! I am Mini Alan. How can I help?</div></div>
<form id="form">
<input id="message" placeholder="Talk to Mini Alan..." autocomplete="off">
<button>Send</button>
</form>
<script>
const chat = document.getElementById('chat');
document.getElementById('form').onsubmit = async (e) => {
 e.preventDefault();
 const input = document.getElementById('message');
 const message = input.value.trim();
 if (!message) return;
 chat.innerHTML += '<div class="msg user"></div>';
 chat.lastChild.textContent = message;
 input.value = '';
 try {
  const r = await fetch('/chat', {
   method:'POST',
   headers:{'Content-Type':'application/json'},
   body:JSON.stringify({message})
  });
  const data = await r.json();
  const reply = document.createElement('div');
  reply.className = 'msg';
  reply.textContent = data.reply;
  chat.appendChild(reply);
 } catch(err) {
  chat.innerHTML += '<div class="msg">Connection error.</div>';
 }
 chat.scrollTop = chat.scrollHeight;
};
</script>
</body>
</html>
"""

@app.route("/")
def home():
    return render_template_string(PAGE)

@app.route("/chat", methods=["POST"])
def chat():
    data = request.get_json(silent=True) or {}
    message = data.get("message", "")
    return jsonify({"reply": "I received your message: " + message})

app.run(host="0.0.0.0", port=5000)
