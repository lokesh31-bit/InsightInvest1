from app.utils.firebase_config import db


def main():
    test_data = {"test": True, "message": "testing from script"}
    doc_ref = db.collection("reports").add(test_data)
    print("Wrote:", doc_ref)

    docs = db.collection("reports").stream()
    for d in docs:
        print(d.id, d.to_dict())


if __name__ == "__main__":
    main()