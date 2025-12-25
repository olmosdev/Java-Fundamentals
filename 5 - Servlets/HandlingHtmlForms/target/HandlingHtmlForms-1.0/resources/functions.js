"use strict";

const validateForm = (form) => {
    let user = form.user; // Type "input" html
    if (user.value === "" || user.value === "Type a username") {
        alert("You must type any username!");
        user.focus();
        user.select();
        return false;
    }

    let password = form.password;
    if (password.value === "" || password.value.length < 6) {
        alert("You must type any password (with a length greater than 5 characters)!");
        password.focus();
        password.select();
        return false;
    }

    let technologies = form.technology; // Type "checkbox" html
    let selectedCheckbox = false;
    for (let i = 0; i < technologies.length; i++) {
        if (technologies[i].checked) {
            selectedCheckbox = true;
        }
    }
    if(!selectedCheckbox){
        alert("You must choose at least one technology option");
        return false;
    }
    
    let genders = form.gender; // Type "radio buttom" 
    let selectedRadio = false;
    for (let i = 0; i < genders.length; i++) {
        if (genders[i].checked) {
            selectedRadio = true;
        }
    }
    if(!selectedRadio){
        alert("You must indicate your gender");
        return false;
    }
    
    let occupation = form.occupation;
    if(occupation.value === ""){
        alert("You must indicate your occupation");
        return false;
    }
    
    alert("Valid form (validated). Sending data to the server.");
    return true;
};