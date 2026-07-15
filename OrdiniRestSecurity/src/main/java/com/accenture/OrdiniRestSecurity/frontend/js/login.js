const URL="http://localhost:8080/auth/login";

async function login(){

    const username=document.getElementById("username").value.trim();

    const password=document.getElementById("password").value.trim();

    const messaggio=document.getElementById("messaggio");

    messaggio.innerHTML="";

    if(username=="" || password==""){

        messaggio.className="error";
        messaggio.innerHTML="Inserire username e password";
        return;

    }

    try{

        const response=await fetch(URL,{

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify({

                username,
                password

            })

        });

        if(response.ok){

            const token=await response.text();

            localStorage.setItem("token",token);

            messaggio.className="success";
            messaggio.innerHTML="Login effettuato.";

            console.log("TOKEN RICEVUTO:");
            console.log(token);

        }

        else if(response.status==401){

            messaggio.className="error";
            messaggio.innerHTML="Username o password errati.";

        }

        else{

            const errore=await response.text();

            messaggio.className="error";
            messaggio.innerHTML=errore;

        }

    }

    catch(e){

        messaggio.className="error";
        messaggio.innerHTML="Server non raggiungibile.";

    }

}