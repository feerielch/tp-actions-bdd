# --- Exercice 1 : base de données ---
git init -b main
git remote add origin https://github.com/TON_PSEUDO/tp-actions-bdd.git
git add .gitignore .gitattributes db .github/workflows/db-check.yml
git commit -m "Ex1 : workflow db-check"
git push -u origin main

# --- Exercice 2 : échec volontaire (average_grade non écrite) ---
cp python-app/students.py /tmp/students_complet.py
sed -i '/^def average_grade/,$ s/^    .*$//' python-app/students.py
sed -i '/^def average_grade/a\    raise NotImplementedError' python-app/students.py
# Version provisoire de ci.yml : job python seul
cp .github/workflows/ci.yml /tmp/ci_complet.yml
sed -n '/^  node:/q;p' /tmp/ci_complet.yml | sed '/strategy:/,+2d; s/\${{ matrix.python-version }}/"3.12"/' > .github/workflows/ci.yml
git add python-app .github/workflows/ci.yml
git commit -m "Ex2 : tests Python"
git push          # job rouge attendu : test_moyenne
# Puis correction
cp /tmp/students_complet.py python-app/students.py
git commit -am "Ex2 : average_grade"
git push          # job vert

# --- Exercice 3 : les 4 langages ---
sed '/strategy:/,+2d; s/\${{ matrix.python-version }}/"3.12"/; /^  build:/,$d' /tmp/ci_complet.yml > .github/workflows/ci.yml
git add node-app java-app php-app .github/workflows/ci.yml
git commit -m "Ex3 : Node, Java, PHP"
git push

# --- Exercice 4 : pipeline complet ---
# D'abord créer le secret DEPLOY_TOKEN sur GitHub (Settings > Secrets and variables > Actions)
cp /tmp/ci_complet.yml .github/workflows/ci.yml
git add .
git commit -m "Ex4 : matrice, build, deploy"
git push          # 7 jobs verts (+ db-check)

git switch -c test-echec
sed -i 's/== 12\.0/== 13.0/' python-app/test_students.py
git commit -am "Test cassé volontairement"
git push -u origin test-echec     # python échoue ; build et deploy ignorés
sed -i 's/== 13\.0/== 12.0/' python-app/test_students.py
git commit -am "Correction du test"
git push          # tests et build verts ; deploy ignoré (pas sur main)
git switch main
