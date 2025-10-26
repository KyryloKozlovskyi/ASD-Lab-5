package ie.atu.sw;

public class InhStoredSequenceListAdapter extends StoredSequenceContext implements SequenceListStore {

	public InhStoredSequenceListAdapter(CharSequence s) {
		super(s);
	}

	@Override
	public void store(CharSequence[] list) throws Exception {
		for (CharSequence cs : list) {
			super.store(cs);
		}
	}

}
