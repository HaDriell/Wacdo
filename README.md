# Projet de Workshop pour Coursenia (Formation Fullstack Spring + Angular)

Le but du projet est de réaliser une application web pour modéliser les affectations des employés de Wacdo, une société fictive de restauration rapide. Une synthèse du sujet est disponible sur le repository.

# User stories

[Google Spreadsheet](https://docs.google.com/spreadsheets/d/1fbvx5WlfL83ZPN_ohhL_TkMTS4C6jeK-grxBVsEjqUs/edit?usp=sharing)

# Installation & Prérequis
## Installer Java 17

TODO : Ajouter une commande à run pour le déploiement d'une JRE sous Ubuntu

## Définir JWT_SECRET

JWT_SECRET est la clef signant les JWT. c'est une variable secrète, elle doit être fournie par l'environnement. Elle doit contenir une chaîne de 32 caractères aléatoires minimum et être encodée en Base64.

```shell
#!/usr/bin/env bash
#install_jwt.sh
if [ "$(id -u)" -ne 0 ]
then
    echo "Error: You need to have elevated privileges" >&2
    exit 1
fi

NAME="JWT_SECRET"
VALUE=$(openssl rand 128 | openssl base64 -A)

if sudo grep -q "^${NAME}=" /etc/environment
then
    sudo sed -i "s|^${NAME}=.*|${NAME}=\"${VALUE}\"|" /etc/environment
    echo "${NAME} was Updated"
else
    echo "${NAME}=\"${VALUE}\"" | sudo tee -a /etc/environment > /dev/null
    echo "${NAME} was Installed"
fi
export ${NAME}=\"${VALUE}\"
```