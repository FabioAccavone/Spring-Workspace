const URL = "http://localhost:8080/auth/registrazione";

async function registrati(){

    const nome=document.getElementById("nome").value.trim();
    const cognome=document.getElementById("cognome").value.trim();
    const username=document.getElementById("username").value.trim();
    const password=document.getElementById("password").value.trim();

    const messaggio=document.getElementById("messaggio");

    messaggio.innerHTML="";

    if(nome=="" ||
        cognome=="" ||
        username=="" ||
        password==""){

        messaggio.className="error";
        messaggio.innerHTML="Compilare tutti i campi";
        return;
    }

    try{

        const response=await fetch(URL,{

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify({

                nome,
                cognome,
                username,
                password
            })
        });

        if(response.ok){

            messaggio.className="success";
            messaggio.innerHTML="Registrazione completata.";

            setTimeout(()=>{

                location.href="login.html";

            },1500);

        }else{

            const errore=await response.text();

            messaggio.className="error";
            messaggio.innerHTML=errore;

        }

    }catch(e){

        messaggio.className="error";
        messaggio.innerHTML="Impossibile contattare il server.";

    }

}