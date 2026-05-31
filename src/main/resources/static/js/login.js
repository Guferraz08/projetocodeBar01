document
  .getElementById("formCadastro")
  .addEventListener("submit", function (event) {
    event.preventDefault(); // Evita que a página recarregue

    const cpf = document.getElementById("cpf").value;
    const email = document.getElementById("email").value;
    const senha = document.getElementById("password").value;

    // Enviando para o Servlet de Cadastro (precisa criar no Java)
    fetch("http://localhost:8080/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/x-www-form-urlencoded",
      },
      body: `cpf=${cpf}&email=${email}&senha=${senha}`,
    })
      .then((res) => res.text())
      .then((data) => {
        if (data === "OK") {
          alert("Cadastro realizado com sucesso!");
          window.location.href = "login.html"; // Redireciona para o login
        } else {
          alert("Erro ao realizar cadastro. Verifique os dados.");
        }
      })
      .catch((error) => {
        console.error("Erro na requisição:", error);
        alert("Erro ao conectar com o servidor.");
      });
  });
