import pytest
from students import connect, add_student, get_student, average_grade


@pytest.fixture
def conn():
    c = connect()
    with c.cursor() as cur:
        cur.execute("TRUNCATE students RESTART IDENTITY")
    c.commit()
    yield c
    c.close()


def test_ajout_et_lecture(conn):
    i = add_student(conn, "Amel", 15)
    assert get_student(conn, i) == {"name": "Amel", "grade": 15.0}


def test_etudiant_absent(conn):
    assert get_student(conn, 999) is None


def test_moyenne(conn):
    add_student(conn, "Amel", 10)
    add_student(conn, "Karim", 14)
    assert average_grade(conn) == 12.0
