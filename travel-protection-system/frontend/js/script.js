// REGISTER

const registerForm =
    document.getElementById("registerForm");

if (registerForm) {

    registerForm.addEventListener(
        "submit",
        function(e){

            e.preventDefault();

            fetch(
                "http://localhost:8080/users/add",
                {
                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    body: JSON.stringify({

                        name:
                        document.getElementById("name").value,

                        email:
                        document.getElementById("email").value,

                        password:
                        document.getElementById("password").value

                    })

                })

                .then(() =>
                    alert("User Registered Successfully"));

        });

}

// LOAD USERS

const table =
    document.getElementById("userTable");

if (table) {
    function loadUsers() {

        fetch("http://localhost:8080/users/all")

            .then(response => {

                if (!response.ok) {
                    throw new Error("Server error");
                }

                return response.json();

            })

            .then(data => {

                const table =
                    document.getElementById("userTable");

                table.innerHTML = "";

                data.forEach(user => {

                    table.innerHTML +=
                        `
<tr>

<td>${user.id}</td>
<td>${user.name}</td>
<td>${user.email}</td>

</tr>
`;

                });

            })

            .catch(error => {

                console.error(error);

                alert("Error loading users");

            });

    }
}